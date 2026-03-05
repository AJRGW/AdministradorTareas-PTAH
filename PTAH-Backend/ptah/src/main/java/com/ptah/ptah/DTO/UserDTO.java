package com.ptah.ptah.DTO;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ptah.ptah.Model.ListaAmigosModel;
import com.ptah.ptah.Model.MensajesModel;
import com.ptah.ptah.Model.NotificacionesModel;
import com.ptah.ptah.Model.PerfilUsuarioModel;
import com.ptah.ptah.Model.RolModel;

import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;

public class UserDTO {
	private Long id_user;
	private String nombre;
	private String apellidos;
	private String nickname;
	private String password;
	private String email;
    private RolModel rol;
    private PerfilUsuarioModel perfilUsuarioModel;
    private Set<ListaAmigosModel> usuario;
	private Set<ListaAmigosModel> amigo;
	private Set<NotificacionesModel> notificaUsuario;
    private Set<NotificacionesModel> notificadoUsuario;
    private Set<MensajesModel> mensajesRecibidos;
    private Set<MensajesModel> mensajesEnviados;
	
    /**
	 * CONSTRUCTOR
	 */
	public UserDTO() {}
	public UserDTO(Long id_user, String nombre, String apellidos, String nickname, 
			String password, String email, RolModel rol, PerfilUsuarioModel perfilUsuarioModel,
			Set<ListaAmigosModel> usuario, Set<ListaAmigosModel> amigo, Set<NotificacionesModel> notificaUsuario,
			Set<NotificacionesModel> notificadoUsuario, Set<MensajesModel> mensajesRecibidos, Set<MensajesModel> mensajesEnviados) {
				this.id_user = id_user;
				this.nombre = nombre;
				this.apellidos = apellidos;
				this.nickname = nickname;
				this.password = password;
				this.email = email;
				this.rol = rol;
				this.perfilUsuarioModel = perfilUsuarioModel;
				this.usuario = usuario;
				this.amigo = amigo;
				this.notificaUsuario = notificaUsuario;
				this.notificadoUsuario = notificadoUsuario;
				this.mensajesRecibidos = mensajesRecibidos;
				this.mensajesEnviados = mensajesEnviados;
			}
	
	/**
	 * GETTERS 
	*/
	public Long getId_user() {return this.id_user;}
	public String getNombre() {return this.nombre;}
	public String getApellidos() {return this.apellidos;}
	public String getNickname() {return this.nickname;}
	public String getPassword() {return this.password;}
	public String getEmail() {return this.email;}
	public RolModel getRol() {return this.rol;}
	public PerfilUsuarioModel getPerfilUsuarioModel() { return this.perfilUsuarioModel; }
	public Set<ListaAmigosModel> getUsuario(){ return this.usuario; }
	public Set<ListaAmigosModel> getAmigo(){ return this.amigo; }
	public Set<NotificacionesModel> getNotificaUsuario(){ return this.notificaUsuario; }
	public Set<NotificacionesModel> getNotificadoUsuario(){ return this.notificadoUsuario; }
	public Set<MensajesModel> getMensajesRecibidos(){ return this.mensajesRecibidos; }
	public Set<MensajesModel> getMensajesEnviados(){ return this.mensajesEnviados; }
	
	/**
	 * SETTERS 
	*/
	public void setId_user(Long id_user) {this.id_user = id_user;}
	public void setNombre(String nombre) {this.nombre = nombre;}
	public void setApellidos(String apellidos) {this.apellidos = apellidos;}
	public void setNickname(String nickname) {this.nickname = nickname;}
	public void setPassword(String password) {this.password = password;}
	public void setEmail(String email) {this.email = email;}
	public void setRol(RolModel rol) {this.rol = rol;}
	public void setPerfilUsuarioModel(PerfilUsuarioModel perfilUsuarioModel) { this.perfilUsuarioModel = perfilUsuarioModel; }
	public void setUsuario(Set<ListaAmigosModel> usuario) { this.usuario = usuario; }
	public void setAmigo(Set<ListaAmigosModel> amigo) { this.amigo = amigo; }
	public void setNotificaUsuario(Set<NotificacionesModel> notificaUsuario) { this.notificaUsuario = notificaUsuario; }
	public void setNotificadoUsuario(Set<NotificacionesModel> notificadoUsuario) { this.notificadoUsuario = notificadoUsuario; }
	public void setMensajesRecibidos(Set<MensajesModel> mensajesRecibidos) { this.mensajesRecibidos = mensajesRecibidos; }
	public void setMensajesEnviados(Set<MensajesModel> mensajesEnviados) { this.mensajesEnviados = mensajesEnviados; }
}
