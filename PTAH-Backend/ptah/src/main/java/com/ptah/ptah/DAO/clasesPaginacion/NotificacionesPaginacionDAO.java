package com.ptah.ptah.DAO.clasesPaginacion;

import java.util.List;

import com.ptah.ptah.DTO.ListaAmigosDTO;
import com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO;

public class NotificacionesPaginacionDAO {

	private List<NotificacionesFiltrosDTO> listado;
	private int totalListado;
	
	public NotificacionesPaginacionDAO(List<NotificacionesFiltrosDTO> listado, int totalListado) {
		this.listado = listado;
		this.totalListado = totalListado;
	}

	public List<NotificacionesFiltrosDTO> getListado() {
		return listado;
	}

	public void setListado(List<NotificacionesFiltrosDTO> listado) {
		this.listado = listado;
	}

	public int getTotalListado() {
		return totalListado;
	}

	public void setTotalListado(int totalListado) {
		this.totalListado = totalListado;
	}
	
}
