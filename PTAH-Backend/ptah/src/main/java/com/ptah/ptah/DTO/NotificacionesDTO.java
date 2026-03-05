package com.ptah.ptah.DTO;

import java.time.LocalDate;

import com.ptah.ptah.Model.TipoNotificacionesModel;
import com.ptah.ptah.Model.UserModel;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class NotificacionesDTO {
	private Long idNotificaciones;
	private TipoNotificacionesModel tipoNotificacion;
	private UserModel usuarioNotifica;
	private UserModel usuarioNotificado;
	private LocalDate fechaCreacion;
	private String notificacionVista;
	private String parametrosNotificacion;
	
	/**
	 * CONSTRUCTOR
	 */
	public NotificacionesDTO() {}
	public NotificacionesDTO(Long idNotificaciones, TipoNotificacionesModel tipoNotificacion, UserModel usuarioNotifica,
			UserModel usuarioNotificado, LocalDate fechaCreacion, String notificacionVista, String parametrosNotificacion) {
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
	public LocalDate getFechaCreacion() {
		return fechaCreacion;
	}
	public void setFechaCreacion(LocalDate fechaCreacion) {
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