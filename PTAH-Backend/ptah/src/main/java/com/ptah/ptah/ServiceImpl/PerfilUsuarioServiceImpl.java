package com.ptah.ptah.ServiceImpl;

import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.PerfilUsuarioDAO;
import com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest.PerfilUsuarioDTORequest;
import com.ptah.ptah.DAO.clasesPDFRequest.PerfilUsuarioPDFRequest;
import com.ptah.ptah.Model.FotoModel;
import com.ptah.ptah.Model.PerfilUsuarioModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.FotoRepository;
import com.ptah.ptah.Repository.PerfilUsuarioRepository;
import com.ptah.ptah.Repository.UserRepository;
import com.ptah.ptah.Service.PerfilUsuarioService;

@Service
public class PerfilUsuarioServiceImpl implements PerfilUsuarioService{
	@Autowired
	PerfilUsuarioRepository perfilUsuarioRepository;
	
	@Autowired
	UserRepository userRepository;
	
	@Autowired
	FotoRepository fotoRepository;
	
	@Override
	public PerfilUsuarioDAO getPerfilUsuarioModelByNickname(String nickname) {
		// TODO Auto-generated method stub
		List<UserModel> listUsersByNickname = this.userRepository.getByNickname(nickname);
		if(listUsersByNickname.size() != 1) {
			return null;
		}else {
			UserModel useri = listUsersByNickname.get(0);
			List<PerfilUsuarioModel> listPerfilUsuario = this.perfilUsuarioRepository.getByUsuario(String.valueOf(useri.getId_user()));
			if(listPerfilUsuario.size() != 1) {
				return null;
			}else {
				PerfilUsuarioModel perfilUsuarioModel = listPerfilUsuario.get(0);
				PerfilUsuarioDAO perfilUsuarioDAO = new PerfilUsuarioDAO();
				perfilUsuarioDAO.setNombre(perfilUsuarioModel.getNombre());
				perfilUsuarioDAO.setApellido1(perfilUsuarioModel.getApellido1());
				perfilUsuarioDAO.setApellido2(perfilUsuarioModel.getApellido2());
				perfilUsuarioDAO.setDni(perfilUsuarioModel.getDni());
				perfilUsuarioDAO.setCiudadResidencia(perfilUsuarioModel.getCiudadResidencia());
				perfilUsuarioDAO.setDomicilio(perfilUsuarioModel.getDomicilio());
				perfilUsuarioDAO.setPuestoTrabajo(perfilUsuarioModel.getPuestoTrabajo());
				perfilUsuarioDAO.setModalidadTrabajo(perfilUsuarioModel.getModalidadTrabajo());
				perfilUsuarioDAO.setIdPerfilUsuario(perfilUsuarioModel.getIdPerfilUsuario());
				perfilUsuarioDAO.setExtension(perfilUsuarioModel.getFoto().getExtension());
				//String base64String = Base64.getEncoder().encodeToString(perfilUsuarioModel.getFoto().getFoto());
				//perfilUsuarioDAO.setFoto(base64String);
				perfilUsuarioDAO.setFoto(String.valueOf(perfilUsuarioModel.getFoto().getIdFoto()));
				return perfilUsuarioDAO;
			}
		}
	}

	@Override
	public GenericResponse modificarPerfilUsuario(PerfilUsuarioDTORequest perfilUsuarioDTORequest) {
		// TODO Auto-generated method stub
		Optional<PerfilUsuarioModel> optionalPerfilUsuarioModel = this.perfilUsuarioRepository.findById(perfilUsuarioDTORequest.getIdPerfilUsuario());
		if(optionalPerfilUsuarioModel.isPresent()) {
			PerfilUsuarioModel perfilUsuarioModel = optionalPerfilUsuarioModel.get();
			String fotoImage = perfilUsuarioDTORequest.getFoto();
			String fotoExtension = perfilUsuarioDTORequest.getExtension();
			FotoModel fotoModel = new FotoModel();
			if(fotoImage != null) {
				try {
					Optional<FotoModel> optionalFotoModel = this.fotoRepository.findById(perfilUsuarioModel.getFoto().getIdFoto());
					if(optionalFotoModel.isPresent()) {
						fotoModel = optionalFotoModel.get();
					}
					if (fotoImage.contains(",")) {
					    fotoExtension = fotoImage.substring(0,fotoImage.indexOf(","));
						fotoImage = fotoImage.substring(fotoImage.indexOf(",") + 1);
					}
					if(fotoExtension.contains("data")) {
						fotoExtension = fotoExtension.substring(fotoExtension.indexOf(":")+1);
					}
					if(fotoExtension.contains("base64")) {
						fotoExtension = fotoExtension.substring(0,fotoExtension.indexOf(";"));
					}
					byte[] base64Decoder = Base64.getDecoder().decode(fotoImage);
					/**File prueba = new File("prueba.png");
					if(!prueba.exists()) {
						prueba.createNewFile();
					}
					FileOutputStream fos = new FileOutputStream(prueba);
					BufferedOutputStream bos = new BufferedOutputStream(fos);
					bos.write(base64Decoder);
					bos.close();
					fos.close();
					*/
					fotoModel.setFoto(base64Decoder);
					fotoModel.setExtension(fotoExtension);
					this.fotoRepository.save(fotoModel);
					perfilUsuarioModel.setFoto(fotoModel);
				}catch(Exception e){
					boolean success = false;
					String message = "ERROR: No se ha podido cargar la foto del perfil de usuario. Inténtelo de nuevo.";
					GenericResponse genericResponse = new GenericResponse(success,message);
					return genericResponse;
				}
			}else {
				fotoModel.setExtension("");
				fotoModel.setFoto("".getBytes());
			}
			perfilUsuarioModel.setNombre(perfilUsuarioDTORequest.getNombre());
			perfilUsuarioModel.setApellido1(perfilUsuarioDTORequest.getApellido1());
			perfilUsuarioModel.setApellido2(perfilUsuarioDTORequest.getApellido2());
			perfilUsuarioModel.setDni(perfilUsuarioDTORequest.getDni());
			perfilUsuarioModel.setCiudadResidencia(perfilUsuarioDTORequest.getCiudadResidencia());
			perfilUsuarioModel.setDomicilio(perfilUsuarioDTORequest.getDomicilio());
			perfilUsuarioModel.setPuestoTrabajo(perfilUsuarioDTORequest.getPuestoTrabajo());
			perfilUsuarioModel.setModalidadTrabajo(perfilUsuarioDTORequest.getModalidadTrabajo());
			this.perfilUsuarioRepository.save(perfilUsuarioModel);
			boolean success = true;
			String message = "OK: Se ha modificado el perfil de usuario con exito.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;	
		}else {
			boolean success = false;
			String message = "ERROR: No se ha podido modificar el perfil de usuario. Inténtelo de nuevo.";
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;
		}
	}

}
