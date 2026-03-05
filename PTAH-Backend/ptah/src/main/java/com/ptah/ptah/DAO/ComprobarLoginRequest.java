package com.ptah.ptah.DAO;

public class ComprobarLoginRequest {
	private String nickname;
	private String passwordEncrypt;
	private String rolName;
	private String vista;
	
	public ComprobarLoginRequest() {}
	public ComprobarLoginRequest(String nickname, String passwordEncrypt, String rolName, String vista) {
		this.nickname = nickname;
		this.passwordEncrypt = passwordEncrypt;
		this.rolName = rolName;
		this.vista = vista;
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
	public String getVista() {
		return vista;
	}
	public void setVista(String vista) {
		this.vista = vista;
	}
	
	
}
