package com.ptah.ptah.DAO.AutorizacionBackend.UserAutorizacionBackendRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;

public class ObtenerUsuarioByNicknameRequest {
	private String nickname;
	private AutorizacionDAO autorizacionBackend;
	
	public ObtenerUsuarioByNicknameRequest() {}
	public ObtenerUsuarioByNicknameRequest(String nickname, AutorizacionDAO autorizacionBackend) {
		this.nickname = nickname;
		this.autorizacionBackend = autorizacionBackend;
	}
	
	public void setNickname(String nickname) { this.nickname = nickname; }
	public void setAutorizacionBackend(AutorizacionDAO autorizacionBackend) { this.autorizacionBackend = autorizacionBackend; }
	
	public String getNickname() { return this.nickname; }
	public AutorizacionDAO getAutorizacionBackend() { return this.autorizacionBackend; } 
}
