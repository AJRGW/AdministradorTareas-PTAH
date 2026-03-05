package com.ptah.ptah.DAO;

public class ComprobarLoginResponse {
	private String message;
	private boolean isCorrectLogin;
	
	public ComprobarLoginResponse() {}
	public ComprobarLoginResponse(String message, boolean isCorrectLogin) {
		this.message = message;
		this.isCorrectLogin = isCorrectLogin;
	}
	public String getMessage() {
		return message;
	}
	public void setMessage(String message) {
		this.message = message;
	}
	public boolean getIsCorrectLogin() {
		return isCorrectLogin;
	}
	public void setIsCorrectLogin(boolean isCorrectLogin) {
		this.isCorrectLogin = isCorrectLogin;
	}
	
	
}
