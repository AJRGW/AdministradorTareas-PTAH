package com.ptah.ptah.DTO.Filtros;

import java.util.List;

import com.ptah.ptah.Model.UserModel;

public class RolFiltrosDTO {
	private Long idRol;
	private String name;
	private String description;
	
	/**
	 * CONSTRUCTOR
	 */
	public RolFiltrosDTO() {}
	public RolFiltrosDTO(Long idRol, String name, String description) {
		this.idRol = idRol;
		this.name = name;
		this.description = description;
	}
	
	/**
	 * GETTERS 
	*/
	public Long getIdRol() {return this.idRol;}
	public String getName() {return this.name;}
	public String getDescription() {return this.description;}
	
	/**
	 * SETTERS 
	*/
	public void setIdRol(Long idRol) {this.idRol = idRol;}
	public void setName(String name) {this.name = name;}
	public void setDescription(String description) {this.description = description;}
}
