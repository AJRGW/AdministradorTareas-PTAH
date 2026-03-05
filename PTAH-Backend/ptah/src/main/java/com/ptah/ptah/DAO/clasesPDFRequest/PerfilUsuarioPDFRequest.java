package com.ptah.ptah.DAO.clasesPDFRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;

public class PerfilUsuarioPDFRequest {
	private String nicknameUserGeneraPDF;
	private String nicknamePerfilUsuarioPDF;
	private AutorizacionDAO autorizacionBackend;
	
	public PerfilUsuarioPDFRequest() {}
	public PerfilUsuarioPDFRequest(String nicknameUserGeneraPDF, String nicknamePerfilUsuarioPDF, AutorizacionDAO autorizacionBackend) {
		this.nicknameUserGeneraPDF = nicknameUserGeneraPDF;
		this.nicknamePerfilUsuarioPDF = nicknamePerfilUsuarioPDF;
		this.autorizacionBackend = autorizacionBackend;
	}
	public String getNicknameUserGeneraPDF() {
		return nicknameUserGeneraPDF;
	}
	public void setNicknameUserGeneraPDF(String nicknameUserGeneraPDF) {
		this.nicknameUserGeneraPDF = nicknameUserGeneraPDF;
	}
	public String getNicknamePerfilUsuarioPDF() {
		return nicknamePerfilUsuarioPDF;
	}
	public void setNicknamePerfilUsuarioPDF(String nicknamePerfilUsuarioPDF) {
		this.nicknamePerfilUsuarioPDF = nicknamePerfilUsuarioPDF;
	}
	
	public AutorizacionDAO getAutorizacionBackend() { return this.autorizacionBackend; }
	public void setAutorizacionDAO(AutorizacionDAO autorizacionBackend) { this.autorizacionBackend = autorizacionBackend; }
}
