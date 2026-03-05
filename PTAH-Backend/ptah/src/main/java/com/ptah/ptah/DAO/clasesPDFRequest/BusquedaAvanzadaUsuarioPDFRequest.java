package com.ptah.ptah.DAO.clasesPDFRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;

public class BusquedaAvanzadaUsuarioPDFRequest {
	private String nicknameUserGeneraPDF;
	private BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios;
	private AutorizacionDAO autorizacionBackend;
	
	public BusquedaAvanzadaUsuarioPDFRequest() {}
	public BusquedaAvanzadaUsuarioPDFRequest(String nicknameUserGeneraPDF, BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios, AutorizacionDAO autorizacionBackend) {
		this.nicknameUserGeneraPDF = nicknameUserGeneraPDF;
		this.busquedaAvanzadaUsuarios = busquedaAvanzadaUsuarios;
		this.autorizacionBackend = autorizacionBackend;
	}
	public String getNicknameUserGeneraPDF() {
		return nicknameUserGeneraPDF;
	}
	public void setNicknameUserGeneraPDF(String nicknameUserGeneraPDF) {
		this.nicknameUserGeneraPDF = nicknameUserGeneraPDF;
	}
	public BusquedaAvanzadaUsuariosDAO getBusquedaAvanzadaUsuarios() {
		return busquedaAvanzadaUsuarios;
	}
	public void setBusquedaAvanzadaUsuarios(BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios) {
		this.busquedaAvanzadaUsuarios = busquedaAvanzadaUsuarios;
	}
	
	public AutorizacionDAO getAutorizacionBackend() { return this.autorizacionBackend; }
	public void setAutorizacionDAO(AutorizacionDAO autorizacionBackend) { this.autorizacionBackend = autorizacionBackend; }
}
