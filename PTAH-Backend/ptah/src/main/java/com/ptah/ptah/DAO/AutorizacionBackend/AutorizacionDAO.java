package com.ptah.ptah.DAO.AutorizacionBackend;

public class AutorizacionDAO {
	private String nickname;
	private String passwordEncrypt;
	private String rolName;
	
	public AutorizacionDAO() {}
	public AutorizacionDAO(String nickname, String passwordEncrypt, String rolName) {
		this.nickname = nickname;
		this.passwordEncrypt = passwordEncrypt;
		this.rolName = rolName;
	}
	
	public void setNickname(String nickname) { this.nickname = nickname; }
	public void setPasswordEncrypt(String passwordEncrypt) { this.passwordEncrypt = passwordEncrypt; }
	public void setRolName(String rolName) { this.rolName = rolName; }
	
	public String getNickname() { return this.nickname; }
	public String getPasswordEncrypt() { return this.passwordEncrypt; }
	public String getRolName() { return this.rolName; }
	
}
