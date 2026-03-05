package com.ptah.ptah.DTO.Filtros;

public class UsuarioFiltrosDTO {
	private Long id_user;
	private String nombre;
	private String apellidos;
	private String nickname;
	private String password;
	private String email;
	private Long idRol;
	
	public UsuarioFiltrosDTO() {}
	public UsuarioFiltrosDTO(Long id_user, String nombre, String apellidos, String nickname, String password, String email, Long idRol) {
		this.id_user = id_user;
		this.nombre = nombre;
		this.apellidos = apellidos;
		this.nickname = nickname;
		this.password = password;
		this.email = email;
		this.idRol = idRol;
	}
	
	public void setId_user(Long id_user) { this.id_user = id_user; }
	public void setNombre(String nombre) { this.nombre = nombre; }
	public void setApellidos(String apellidos) { this.apellidos = apellidos; }
	public void setNickname(String nickname) { this.nickname = nickname; }
	public void setPassword(String password) { this.password = password; }
	public void setEmail(String email) { this.email = email; }
	public void setIdRol(Long idRol) { this.idRol = idRol; }
	
	public Long getId_user() { return this.id_user; }
	public String getNombre() { return this.nombre; }
	public String getApellidos() { return this.apellidos; }
	public String getNickname() { return this.nickname; }
	public String getPassword() { return this.password; }
	public String getEmail() { return this.email; }
	public Long getIdRol() { return this.idRol; }
}
