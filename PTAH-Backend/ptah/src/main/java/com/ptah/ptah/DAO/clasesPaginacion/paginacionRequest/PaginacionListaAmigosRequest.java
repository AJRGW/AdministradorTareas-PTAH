package com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;

public class PaginacionListaAmigosRequest {
	private int page;
	private int size;
	private String nickname;
	private AutorizacionDAO autorizacionBackend;
	
	public PaginacionListaAmigosRequest() {}
	public PaginacionListaAmigosRequest(int page, int size, String nickname, AutorizacionDAO autorizacionBackend) {
		this.page = page;
		this.size = size;
		this.nickname = nickname;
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
	
	public String getNickname() { return this.nickname; }
	public void setNickname(String nickname) { this.nickname = nickname; }
	
	public AutorizacionDAO getAutorizacionBackend() { return this.autorizacionBackend; }
	public void setAutorizacionDAO(AutorizacionDAO autorizacionBackend) { this.autorizacionBackend = autorizacionBackend; }
}
