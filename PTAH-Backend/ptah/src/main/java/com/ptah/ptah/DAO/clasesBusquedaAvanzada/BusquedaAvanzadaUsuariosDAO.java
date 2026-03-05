package com.ptah.ptah.DAO.clasesBusquedaAvanzada;

public class BusquedaAvanzadaUsuariosDAO {
	private String nombre;
	private String apellidos;
	private String nickname;
	private String email;
	private Long idRol;
	
	public BusquedaAvanzadaUsuariosDAO() {}
	public BusquedaAvanzadaUsuariosDAO(String nombre, String apellidos, String nickname, String email, Long idRol) {
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.nickname = nickname;
		this.email = email;
		this.idRol = idRol;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellidos() {
		return apellidos;
	}
	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}
	public String getNickname() {
		return nickname;
	}
	public void setNickname(String nickname) {
		this.nickname = nickname;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public Long getIdRol() {
		return idRol;
	}
	public void setIdRol(Long idRol) {
		this.idRol = idRol;
	}
	
	
}
