package com.ptah.ptah.Model;

import java.util.List;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "USER")
public class UserModel {
	@Id
	@Column(name = "ID_USER")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id_user;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "APELLIDOS")
	private String apellidos;
	
	@Column(name = "NICKNAME")
	private String nickname;
	
	@Column(name = "PASSWORD")
	private String password;
	
	@Column(name = "EMAIL")
	private String email;
	
	@ManyToOne
	@JoinColumn(name = "ROL", nullable = false)
	private RolModel rol;
	
	@OneToOne(mappedBy = "usuario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private PerfilUsuarioModel perfilUsuarioModel;
	
	@OneToMany(mappedBy = "usuario", fetch = FetchType.LAZY)
	@JsonIgnore
	private Set<ListaAmigosModel> usuario; // Quien tiene a este usuario como amigo
	
	@OneToMany(mappedBy = "amigo", fetch = FetchType.LAZY)
	@JsonIgnore
	private Set<ListaAmigosModel> amigo; // Quienes tienen a este usuario como amigo
	
	@OneToMany(mappedBy = "usuarioNotifica", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<NotificacionesModel> notificaUsuario;
	
	@OneToMany(mappedBy = "usuarioNotificado", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<NotificacionesModel> notificadoUsuario;
	
	@OneToMany(mappedBy = "remitente", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<MensajesModel> mensajesRecibidos;
	
	@OneToMany(mappedBy = "destinatario", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<MensajesModel> mensajesEnviados;
	
	/**
	 * CONSTRUCTOR
	 */
	public UserModel() {}
	public UserModel(Long id_user, String nombre, String apellidos, String nickname, 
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
