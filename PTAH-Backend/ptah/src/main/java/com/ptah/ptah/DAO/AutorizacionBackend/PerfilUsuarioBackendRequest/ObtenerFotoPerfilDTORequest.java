package com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;

public class ObtenerFotoPerfilDTORequest {
	private Long idFoto;
	private AutorizacionDAO autorizacionBackend;
	
	public ObtenerFotoPerfilDTORequest() {}
	public ObtenerFotoPerfilDTORequest(Long idFoto, AutorizacionDAO autorizacionBackend) {
		this.idFoto = idFoto;
		this.autorizacionBackend = autorizacionBackend;
	}
	public Long getIdFoto() {
		return idFoto;
	}
	public void setIdFoto(Long idFoto) {
		this.idFoto = idFoto;
	}
	public AutorizacionDAO getAutorizacionBackend() {
		return autorizacionBackend;
	}
	public void setAutorizacionBackend(AutorizacionDAO autorizacionBackend) {
		this.autorizacionBackend = autorizacionBackend;
	}
	
	
}
