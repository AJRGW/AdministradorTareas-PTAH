package com.ptah.ptah.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;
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
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "NOTIFICACIONES")
public class NotificacionesModel {
	@Id
	@Column(name = "ID_NOTIFICACIONES")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idNotificaciones;
	
	@ManyToOne
	@JoinColumn(name = "TIPO_NOTIFICACION", nullable = false)
	@JsonIgnore
	private TipoNotificacionesModel tipoNotificacion;
	
	@ManyToOne
	@JoinColumn(name = "USUARIO_NOTIFICA", nullable = false)
	@JsonIgnore
	private UserModel usuarioNotifica;
	
	@ManyToOne
	@JoinColumn(name = "USUARIO_NOTIFICADO", nullable = false)
	@JsonIgnore
	private UserModel usuarioNotificado;
	
	@Column(name = "FECHA_CREACION")
	private LocalDateTime fechaCreacion;
	
	@Column(name = "NOTIFICACION_VISTA")
	private String notificacionVista;
	
	@Column(name = "PARAMETROS_NOTIFICACION")
	private String parametrosNotificacion;
	
	/**
	 * CONSTRUCTOR
	 */
	public NotificacionesModel() {}
	public NotificacionesModel(Long idNotificaciones, TipoNotificacionesModel tipoNotificacion, UserModel usuarioNotifica,
			UserModel usuarioNotificado, LocalDateTime fechaCreacion, String notificacionVista, String parametrosNotificacion) {
		this.idNotificaciones = idNotificaciones;
		this.tipoNotificacion = tipoNotificacion;
		this.usuarioNotifica = usuarioNotifica;
		this.usuarioNotificado = usuarioNotificado;
		this.fechaCreacion = fechaCreacion;
		this.notificacionVista = notificacionVista;
		this.parametrosNotificacion = parametrosNotificacion;
	}
	
	
	public Long getIdNotificaciones() {
		return idNotificaciones;
	}
	public void setIdNotificaciones(Long idNotificaciones) {
		this.idNotificaciones = idNotificaciones;
	}
	public TipoNotificacionesModel getTipoNotificacion() {
		return tipoNotificacion;
	}
	public void setTipoNotificacion(TipoNotificacionesModel tipoNotificacion) {
		this.tipoNotificacion = tipoNotificacion;
	}
	public UserModel getUsuarioNotifica() {
		return usuarioNotifica;
	}
	public void setUsuarioNotifica(UserModel usuarioNotifica) {
		this.usuarioNotifica = usuarioNotifica;
	}
	public UserModel getUsuarioNotificado() {
		return usuarioNotificado;
	}
	public void setUsuarioNotificado(UserModel usuarioNotificado) {
		this.usuarioNotificado = usuarioNotificado;
	}
	public LocalDateTime getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(LocalDateTime fechaCreacion) {
		this.fechaCreacion = fechaCreacion;
	}
	public String getNotificacionVista() {
		return notificacionVista;
	}
	public void setNotificacionVista(String notificacionVista) {
		this.notificacionVista = notificacionVista;
	}
	public String getParametrosNotificacion() {
		return parametrosNotificacion;
	}
	public void setParametrosNotificacion(String parametrosNotificacion) {
		this.parametrosNotificacion = parametrosNotificacion;
	}
	
	
}