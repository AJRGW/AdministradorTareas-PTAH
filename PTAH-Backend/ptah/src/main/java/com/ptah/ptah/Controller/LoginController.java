package com.ptah.ptah.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.DAO.ComprobarLoginRequest;
import com.ptah.ptah.DAO.ComprobarLoginResponse;
import com.ptah.ptah.DAO.LoginRequest;
import com.ptah.ptah.DAO.LoginResponse;
import com.ptah.ptah.Service.LoginService;
import com.ptah.ptah.Service.UserService;

@RestController
@RequestMapping("/login")
public class LoginController {
	
	@Autowired
	LoginService loginService;
	
	@PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest loginRequest) throws Exception {
		//System.out.println("Nickname: " + loginRequest.getNickname());
		//System.out.println("Password: " + loginRequest.getPassword());
		LoginResponse loginResponse = this.loginService.login(loginRequest.getNickname(), loginRequest.getPassword());
        if(loginResponse.getMessage().contains("ERROR")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(loginResponse);        	
        }else {
            String token = generateToken(loginRequest.getNickname()); // método ficticio
            return ResponseEntity.ok(loginResponse);
        }
    }

	@PostMapping("/comprobarLoginConVista")
	public ResponseEntity<ComprobarLoginResponse> comprobarLogin(@RequestBody ComprobarLoginRequest comprobarLoginRequest) throws Exception{
		ComprobarLoginResponse comprobarLogicResponse = this.loginService.comprobarLogin(comprobarLoginRequest.getNickname(), comprobarLoginRequest.getPasswordEncrypt(), comprobarLoginRequest.getRolName(), comprobarLoginRequest.getVista());
		if(comprobarLogicResponse.getMessage().contains("ERROR")) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(comprobarLogicResponse);        	
        }else {
            //String token = generateToken(loginRequest.getNickname()); // método ficticio
            return ResponseEntity.ok(comprobarLogicResponse);
        }
	}
	
	
    private String generateToken(String username) {
        return "dummy-jwt-token";
    }
}
