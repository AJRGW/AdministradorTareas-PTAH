package com.ptah.ptah.ServiceImpl;

import java.util.List;
import java.util.Optional;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.UsuarioDAO;
import com.ptah.ptah.DAO.AutorizacionBackend.UserAutorizacionBackendRequest.UsuarioDTORequest;
import com.ptah.ptah.DTO.Filtros.UsuarioFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.FotoModel;
import com.ptah.ptah.Model.PerfilUsuarioModel;
import com.ptah.ptah.Model.RolModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.UserRepository;
import com.ptah.ptah.Repository.FotoRepository;
import com.ptah.ptah.Repository.PerfilUsuarioRepository;
import com.ptah.ptah.Repository.RolRepository;
import com.ptah.ptah.Service.UserService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

@Service
public class UserServiceImpl implements UserService{

	@Autowired
	UserRepository userRepository;
	
	@Autowired
	RolRepository rolRepository;
	
	@Autowired
	PerfilUsuarioRepository perfilUsuarioRepository;
	
	@Autowired
	FotoRepository fotoRepository;
	
	@Override
	public UsuarioFiltrosDTO getUsuarioFiltrosDTOByNickname(String nickname) throws Exception {
		// TODO Auto-generated method stub
		List<UsuarioFiltrosDTO> listUsersByNickname = this.userRepository.getUsuarioFiltrosDTOByNickname(nickname);
		if(listUsersByNickname.size() != 1) {
			return null;
		}else {
			UsuarioFiltrosDTO useri = listUsersByNickname.get(0);
			UsuarioFiltrosDTO usuarioReturn = new UsuarioFiltrosDTO();
			usuarioReturn.setId_user(useri.getId_user());
			usuarioReturn.setNombre(useri.getNombre());
			usuarioReturn.setApellidos(useri.getApellidos());
			usuarioReturn.setNickname(useri.getNickname());
			
			CryptoUtil cryptoUtil = new CryptoUtil();
			SecretKey secretKey = cryptoUtil.generateKey(cryptoUtil.getPassword());
			String passwordDecrypt = cryptoUtil.decrypt(useri.getPassword(), secretKey);
			usuarioReturn.setPassword(passwordDecrypt);
			usuarioReturn.setEmail(useri.getEmail());
			usuarioReturn.setIdRol(useri.getIdRol());
			
			return usuarioReturn;
		}
	}
	
	@Override
	public UserModel getUserModelByNickname(String nickname) {
		List<UserModel> listUsersByNickname = this.userRepository.getByNickname(nickname);
		if(listUsersByNickname.size() != 1) {
			return null;
		}else {
			return listUsersByNickname.get(0);
		}
	}

	@Override
	public GenericResponse insertarUsuario(UsuarioDTORequest usuarioDTORequest) throws Exception {
		// TODO Auto-generated method stub
		List<RolModel> newRol = this.rolRepository.getRolByIdRol(usuarioDTORequest.getIdRol());
		if(newRol.size() != 1) {
			boolean success = false;
			String message = "ERROR: No se ha podido insertar el usuario. Inténtelo de nuevo.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;		
		}else {
			boolean success = false;
			String message = "";
			RolModel roli = newRol.get(0);
			
			String nickname = usuarioDTORequest.getNickname();
			List<UserModel> existsNickname = this.userRepository.getByNickname(nickname);
			if(existsNickname.size() != 0) {
				success = false;
				message = "ERROR: Ya existe un usuario con el mismo nickname.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;
			}
			
			String email = usuarioDTORequest.getEmail();
			List<UserModel> existsEmail = this.userRepository.getByEmail(email);
			if(existsEmail.size() != 0) {
				success = false;
				message = "ERROR: Ya existe un usuario con el mismo email.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;
			}
			
			
			
			String nombre = usuarioDTORequest.getNombre();
			String apellidos = usuarioDTORequest.getApellidos();
			String password = usuarioDTORequest.getPassword();
			CryptoUtil cryptoUtil = new CryptoUtil();
			SecretKey secretKey = cryptoUtil.generateKey(cryptoUtil.getPassword());
			String passwordEncrypt = cryptoUtil.encrypt(password, secretKey);
			
			UserModel userModel = new UserModel();
			userModel.setNombre(nombre);
			userModel.setApellidos(apellidos);
			userModel.setNickname(nickname);
			userModel.setEmail(email);
			userModel.setPassword(passwordEncrypt);
			userModel.setRol(roli);
			
			userRepository.save(userModel);
			
			List<UserModel> userList = this.userRepository.getByNickname(nickname);
			if(userList.size() != 1) {
				success = false;
				message = "ERROR: Ha habido un problema de conexión, inténtelo más tarde.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;				
			}else {
				UserModel userModeli = userList.get(0);
				
				try {
					
					FotoModel fotoi = new FotoModel();
					fotoi.setFoto(new byte[0]);
					fotoi.setExtension("-1");
					FotoModel fotoAddi = this.fotoRepository.save(fotoi);
					
					try {
						PerfilUsuarioModel perfilUsuarioModel = new PerfilUsuarioModel();
						perfilUsuarioModel.setUsuario(userModeli);
						perfilUsuarioModel.setFoto(fotoAddi);
						this.perfilUsuarioRepository.save(perfilUsuarioModel);
					}catch(Exception ee) {
						this.userRepository.delete(userModeli);
						this.fotoRepository.delete(fotoAddi);
						success = false;
						message = "ERROR: Ha ocurrido un error interno en la aplicacion, intentelo mas tarde o contacte con el servicio técnico.";
						GenericResponse genericResponse = new GenericResponse(success,message);
						return genericResponse;
					}
				}catch(Exception e) {
					this.userRepository.delete(userModeli);
					success = false;
					message = "ERROR: Ha ocurrido un error interno en la aplicacion, intentelo mas tarde o contacte con el servicio técnico.";
					GenericResponse genericResponse = new GenericResponse(success,message);
					return genericResponse;
				}
			}
			
			success = true;
			message = "OK: El usuario con nickname " + nickname + " ha sido dado de alta satisfactoriamente.";
			GenericResponse genericResponse = new GenericResponse(success, message);
			return genericResponse;
		}
	}

	@Override
	public GenericResponse modificarUsuario(UsuarioDTORequest usuarioDTORequest) throws Exception {
		// TODO Auto-generated method stub
		try {
			List<UserModel> userList = this.userRepository.getUserById(usuarioDTORequest.getId_user());
			if(userList.size() != 1) {
				boolean success = false;
				String message = "ERROR: No se ha podido modificar el usuario. Inténtelo de nuevo.";
				GenericResponse genericResponse = new GenericResponse(success,message);
				return genericResponse;		
			}else {
				UserModel userModificar = userList.get(0);
				
				CryptoUtil crypto = new CryptoUtil();
				SecretKey secretKey = crypto.generateKey(crypto.getPassword());
				String passwordEncrypt = crypto.encrypt(usuarioDTORequest.getPassword(), secretKey);
				userModificar.setPassword(passwordEncrypt);
				userModificar.setNickname(usuarioDTORequest.getNickname());
				userModificar.setNombre(usuarioDTORequest.getNombre());
				userModificar.setApellidos(usuarioDTORequest.getApellidos());
				userModificar.setEmail(usuarioDTORequest.getEmail());
				
				List<RolModel> newRol = this.rolRepository.getRolByIdRol(usuarioDTORequest.getIdRol());
				if(newRol.size() != 1) {
					boolean success = false;
					String message = "ERROR: No se ha podido modificar el usuario. Inténtelo de nuevo.";
					GenericResponse genericResponse = new GenericResponse(success,message);
					return genericResponse;		
				}else {
					userModificar.setRol(newRol.get(0));
				}
				
				this.userRepository.save(userModificar);

				boolean success = true;
				String message = "OK: El usuario con nickname " + userModificar.getNickname() + " se ha modificado con éxito.";
				GenericResponse genericResponse = new GenericResponse(success,message);
				return genericResponse;	
			}
		}catch(Exception e) {
			boolean success = false;
			String message = "ERROR: No se ha podido modificar el usuario. Inténtelo de nuevo.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;
		}
	}

	@Override
	public List<UserModel> getAllUsers(){
		return this.userRepository.findAll();
	}

	@Override
	public List<UsuarioYperfilUsuarioInfoFiltrosDTO> getFilterUsers(String nombre, String apellidos, String nickname, String email, Long idRol) {
		// TODO Auto-generated method stub
		
		return this.userRepository.busquedaAvanzadaUsuariosConFiltros(nombre, apellidos, nickname, email, idRol);
	}

	@Override
	public GenericResponse eliminarUsuario(String nicknameParam) throws Exception {
		// TODO Auto-generated method stub
		String message = "";
		boolean success = false;
		
		String nickname = nicknameParam;
		
		List<UserModel> userList = this.userRepository.getByNickname(nickname);
		if(userList.size() != 1) {
			success = false;
			message = "ERROR: No se ha podido eliminar el usuario. Inténtelo de nuevo.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;
		}
		UserModel user = userList.get(0);
		PerfilUsuarioModel perfilUsuario = user.getPerfilUsuarioModel();
		FotoModel foto = perfilUsuario.getFoto();
				
		try {
			this.userRepository.delete(user);
			success = true;
			message = "OK: Se ha eliminado el usuario "+nickname+" con éxito.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;
		}catch(Exception e) {
			this.userRepository.save(user);
			success = false;
			message = "ERROR: No se ha podido eliminar el usuario. Inténtelo de nuevo.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;
		}
	}
	
	@Override
	public List<UsuarioYperfilUsuarioInfoFiltrosDTO> getAllUsersCargaMenosPesada(){
		return this.userRepository.getAllUsersCargaMenosPesada();
	}
	
	@Override
	public List<UsuarioYperfilUsuarioInfoFiltrosDTO> getUsersByNicknameCargaMenosPesada(String nickname){
		return this.userRepository.getUsersByNicknameCargaMenosPesada(nickname);
	}
	
	@Override
	public List<UsuarioYperfilUsuarioInfoFiltrosDTO> busquedaLikeUsersByNicknameCargaMenosPesada(String nickname){
		return this.userRepository.busquedaLikeUsersByNicknameCargaMenosPesada(nickname);
	}
}
