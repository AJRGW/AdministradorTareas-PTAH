package com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;

public class PaginacionUsuariosRequest {
	private int page;
	private int size;
	private BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios;
	private AutorizacionDAO autorizacionBackend;
	
	public PaginacionUsuariosRequest() {}
	public PaginacionUsuariosRequest(int page, int size, BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios, AutorizacionDAO autorizacionBackend) {
		this.page = page;
		this.size = size;
		this.busquedaAvanzadaUsuarios = busquedaAvanzadaUsuarios;
		this.autorizacionBackend = autorizacionBackend;
	}
	public int getPage() {
		return page;
	}
	public void setPage(int page) {
		this.page = page;
	}
	public int getSize() {
		return size;
	}
	public void setSize(int size) {
		this.size = size;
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
