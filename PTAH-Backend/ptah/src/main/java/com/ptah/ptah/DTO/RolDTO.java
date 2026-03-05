package com.ptah.ptah.DTO;

import java.util.List;

import com.ptah.ptah.Model.UserModel;

public class RolDTO {
	private Long idRol;
	private String name;
	private String description;
	private List<UserModel> users;
	
	/**
	 * CONSTRUCTOR
	 */
	public RolDTO() {}
	public RolDTO(Long idRol, String name, String description, List<UserModel> users) {
		this.idRol = idRol;
		this.name = name;
		this.description = description;
		this.users = users;
	}
	
	/**
	 * GETTERS 
	*/
	public Long getIdRol() {return this.idRol;}
	public String getName() {return this.name;}
	public String getDescription() {return this.description;}
	public List<UserModel> getUsers(){return this.users;}
	
	/**
	 * SETTERS 
	*/
	public void setIdRol(Long idRol) {this.idRol = idRol;}
	public void setName(String name) {this.name = name;}
	public void setDescription(String description) {this.description = description;}
	public void setUsers(List<UserModel> users) {this.users = users;}
}
