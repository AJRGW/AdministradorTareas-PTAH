package com.ptah.ptah.DAO;

public class LoginResponse {
	private String message;
	private String token;
	private boolean loginSuccess;
	private String nickname;
	private String passwordEncrypt;
	private String rolName;
	
	public LoginResponse(String message, String token, boolean loginSuccess, String nickname, String passwordEncrypt, String rolName) {
        this.message = message;
        this.token = token;
        this.loginSuccess = loginSuccess;
        this.nickname = nickname;
        this.passwordEncrypt = passwordEncrypt;
        this.rolName = rolName;
    }

    // Getters y setters
    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    
    public boolean getLoginSuccess() {
    	return loginSuccess;
    }
    
    public void setLoginSuccess(boolean loginSuccess) {
    	this.loginSuccess = loginSuccess;
    }

	public String getNickname() {
		return nickname;
	}

	public void setNickname(String nickname) {
		this.nickname = nickname;
	}

	public String getPasswordEncrypt() {
		return passwordEncrypt;
	}

	public void setPasswordEncrypt(String passwordEncrypt) {
		this.passwordEncrypt = passwordEncrypt;
	}

	public String getRolName() {
		return rolName;
	}

	public void setRolName(String rolName) {
		this.rolName = rolName;
	}
}
