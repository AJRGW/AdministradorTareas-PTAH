package com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;

public class ObtenerPerfilUsuarioDTORequest {
	private String nickname;
	private AutorizacionDAO autorizacionBackend;
	
	public ObtenerPerfilUsuarioDTORequest() {}
	public ObtenerPerfilUsuarioDTORequest(String nickname, AutorizacionDAO autorizacionBackend) {
		this.nickname = nickname;
		this.autorizacionBackend = autorizacionBackend;
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	public AutorizacionDAO getAutorizacionBackend() {
		return autorizacionBackend;
	}
	public void setAutorizacionBackend(AutorizacionDAO autorizacionBackend) {
		this.autorizacionBackend = autorizacionBackend;
	}
	
	
}
