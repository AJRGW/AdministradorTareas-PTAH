package com.ptah.ptah.ServiceImpl;

import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.ComprobarLoginResponse;
import com.ptah.ptah.DAO.LoginResponse;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Service.LoginService;
import com.ptah.ptah.Service.UserService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

@Service
public class LoginServiceImpl implements LoginService{
	
	@Autowired
	UserService userService;
	
	public LoginResponse login(String nickname, String password) throws Exception {
		
		UserModel user = userService.getUserModelByNickname(nickname);
		String message = "";
		if(user == null) {
			message = "ERROR: En login, usuario no existe en base de datos o existen duplicados";
			return new LoginResponse(message, null, false, null, null, null);
		}else {
			String nicknameUser = user.getNickname();
			String passwordUser = user.getPassword();
			CryptoUtil cryptoUtil = new CryptoUtil();
			SecretKey secretKey = cryptoUtil.generateKey(cryptoUtil.getPassword());
			String decodedPassword = cryptoUtil.decrypt(passwordUser, secretKey);
			if(decodedPassword.equals(password)) {
				message = "OK: Login correcto.";
				return new LoginResponse(message, null, true, nicknameUser, passwordUser, user.getRol().getName());
			}else {
				message = "ERROR: Contraseña incorrecta.";
				return new LoginResponse(message, null, false, null, null, null);
			}
		}
	}

	@Override
	public ComprobarLoginResponse comprobarLogin(String nickname, String password, String rol, String vista) throws Exception {
		// TODO Auto-generated method stub
		UserModel user = userService.getUserModelByNickname(nickname);
		String message = "";
		boolean isCorrectLogin = false;
		if(user == null) {
			message = "ERROR: No existe el usuario en base de datos.";
			isCorrectLogin = false;
			return new ComprobarLoginResponse(message, isCorrectLogin);
		}else {
			String nicknameUserFromBBDD = user.getNickname();
			String passwordUserFromBBDD = user.getPassword();
			CryptoUtil cryptoUtil = new CryptoUtil();
			SecretKey secretKey = cryptoUtil.generateKey(cryptoUtil.getPassword());
			String decodedPassword = cryptoUtil.decrypt(passwordUserFromBBDD, secretKey);
			String rolNameUserFromBBDD = user.getRol().getName();
			
			String passwordDecryptParam = cryptoUtil.decrypt(password, secretKey);
			if(nickname.equals(nicknameUserFromBBDD)) {
				if(decodedPassword.equals(passwordDecryptParam)) {
					if(rol.equals(rolNameUserFromBBDD)) {
						boolean seCorrespondeVistaConRol = true;
						if(vista.equals("RootPTAH")) {
							if(!rol.equals("Root")) {
								seCorrespondeVistaConRol = false;
							}
						}else if(vista.equals("ResponsableCliente")) {
							if(!rol.equals("ClientWorker")) {
								seCorrespondeVistaConRol = false;
							}
						}else if(vista.equals("JefeProyecto")) {
							if(!rol.equals("AdminProject")) {
								seCorrespondeVistaConRol = false;
							}
						}else if(vista.equals("ClientePTAH")) {
							if(!rol.equals("Client")) {
								seCorrespondeVistaConRol = false;
							}
						}else if(vista.equals("AdminPTAH")) {
							if(!rol.equals("AdminPTAH")) {
								seCorrespondeVistaConRol = false;
							}
						}else if(vista.equals("Worker")) {
							if(!rol.equals("Worker")) {
								seCorrespondeVistaConRol = false;
							}
						}
						
						if(seCorrespondeVistaConRol) {
							message = "OK: Usuario logueado con exito en la vista adecuada";
							isCorrectLogin = true;
						}else {
							message = "ERROR: En las comprobaciones, 403.";
							isCorrectLogin = false;
						}
					}else {
						message = "ERROR: En las comprobaciones, 403.";
						isCorrectLogin = false;
					}
				}else {
					message = "ERROR: En las comprobaciones, 403.";
					isCorrectLogin = false;
				}
			}else {
				message = "ERROR: En las comprobaciones, 403.";
				isCorrectLogin = false;
			}
			return new ComprobarLoginResponse(message,isCorrectLogin);
		}
	}
}
