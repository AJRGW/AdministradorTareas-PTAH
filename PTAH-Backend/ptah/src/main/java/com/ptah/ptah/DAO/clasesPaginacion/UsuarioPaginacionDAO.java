package com.ptah.ptah.DAO.clasesPaginacion;

import java.util.List;

import com.ptah.ptah.DTO.UserDTO;

public class UsuarioPaginacionDAO {
	private List<UserDTO> listado;
	private int totalListado;
	
	public UsuarioPaginacionDAO(List<UserDTO> listado, int totalListado) {
		this.listado = listado;
		this.totalListado = totalListado;
	}

	public List<UserDTO> getListado() {
		return listado;
	}

	public void setListado(List<UserDTO> listado) {
		this.listado = listado;
	}

	public int getTotalListado() {
		return totalListado;
	}

	public void setTotalListado(int totalListado) {
		this.totalListado = totalListado;
	}
	
	
}
