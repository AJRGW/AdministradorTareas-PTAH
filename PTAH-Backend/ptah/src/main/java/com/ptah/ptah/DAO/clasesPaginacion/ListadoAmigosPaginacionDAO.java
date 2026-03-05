package com.ptah.ptah.DAO.clasesPaginacion;

import java.util.List;

import com.ptah.ptah.DTO.ListaAmigosDTO;
import com.ptah.ptah.DTO.UserDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;

public class ListadoAmigosPaginacionDAO {

	private List<UsuarioYperfilUsuarioInfoFiltrosDTO> listado;
	private int totalListado;
	
	public ListadoAmigosPaginacionDAO(List<UsuarioYperfilUsuarioInfoFiltrosDTO> listado, int totalListado) {
		this.listado = listado;
		this.totalListado = totalListado;
	}

	public List<UsuarioYperfilUsuarioInfoFiltrosDTO> getListado() {
		return listado;
	}

	public void setListado(List<UsuarioYperfilUsuarioInfoFiltrosDTO> listado) {
		this.listado = listado;
	}

	public int getTotalListado() {
		return totalListado;
	}

	public void setTotalListado(int totalListado) {
		this.totalListado = totalListado;
	}
	
	
}