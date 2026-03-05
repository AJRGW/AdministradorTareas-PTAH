package com.ptah.ptah.Service;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.ComprobarLoginResponse;
import com.ptah.ptah.DAO.LoginResponse;

@Service
public interface LoginService {
	LoginResponse login(String nickname, String password) throws Exception;
	ComprobarLoginResponse comprobarLogin(String nickname, String password, String rol, String vista) throws Exception ;
}
