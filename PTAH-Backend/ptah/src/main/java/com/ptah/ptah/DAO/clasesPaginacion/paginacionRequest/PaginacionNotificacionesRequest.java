package com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest;

public class PaginacionNotificacionesRequest {
	private int page;
	private int size;
	private String nickname;
	
	public PaginacionNotificacionesRequest() {}
	public PaginacionNotificacionesRequest(int page, int size, String nickname) {
		this.page = page;
		this.size = size;
		this.nickname = nickname;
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
}
