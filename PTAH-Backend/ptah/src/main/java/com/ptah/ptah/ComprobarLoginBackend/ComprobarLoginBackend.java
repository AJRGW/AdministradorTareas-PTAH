package com.ptah.ptah.ComprobarLoginBackend;

import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpRequest;
import org.springframework.stereotype.Component;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.UserRepository;
import com.ptah.ptah.Service.UserService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class ComprobarLoginBackend {
	
	@Autowired
	UserRepository userRepository;
	
	public boolean comprobarLoginBackend(AutorizacionDAO autorizacionDAO) throws Exception {
		boolean loginCorrecto = false;
		
		String nickname = autorizacionDAO.getNickname();
		String passwordEncrypt = autorizacionDAO.getPasswordEncrypt();
		String rolName = autorizacionDAO.getRolName();
		
		List<UserModel> userList = this.userRepository.getByNickname(nickname);
		if(userList.size() == 1) {
			UserModel user = userList.get(0);
			if(user.getNickname().equals(nickname)) {
				CryptoUtil cryptoUtil = new CryptoUtil();
				SecretKey secretKey = cryptoUtil.generateKey(cryptoUtil.getPassword());
				String passwordDecryptParam = cryptoUtil.decrypt(passwordEncrypt, secretKey);
				String passwordDecryptUser = cryptoUtil.decrypt(user.getPassword(), secretKey);
				if(passwordDecryptParam.equals(passwordDecryptUser)) {
					if(rolName.equals(user.getRol().getName())) {
						loginCorrecto = true;
					}
				}
			}
		}
		return loginCorrecto;
	}
}
