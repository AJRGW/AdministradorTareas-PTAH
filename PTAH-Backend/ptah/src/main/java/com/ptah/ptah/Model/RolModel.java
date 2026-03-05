package com.ptah.ptah.Model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "ROL")
public class RolModel {
	@Id
	@Column(name = "ID_ROL")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idRol;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@OneToMany(mappedBy = "rol", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private List<UserModel> users;
	
	/**
	 * CONSTRUCTOR
	 */
	public RolModel() {}
	public RolModel(Long idRol, String name, String description, List<UserModel> users) {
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
