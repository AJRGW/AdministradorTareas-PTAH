package com.ptah.ptah.DTO.Filtros;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ptah.ptah.Model.TipoNotificacionesModel;
import com.ptah.ptah.Model.UserModel;

public class NotificacionesFiltrosDTO {
	private Long idNotificaciones;
	private String usuarioNotificaNickname;
	private String usuarioNotificadoNickname;
	private LocalDateTime fechaCreacion;
	private String notificacionVista;
	private String parametrosNotificacion;
	
	/**
	 * CONSTRUCTOR
	 */
	public NotificacionesFiltrosDTO() {}
	public NotificacionesFiltrosDTO(Long idNotificaciones,String usuarioNotificaNickname,
			String usuarioNotificadoNickname, LocalDateTime fechaCreacion, String notificacionVista, String parametrosNotificacion) {
		this.idNotificaciones = idNotificaciones;
		this.usuarioNotificaNickname = usuarioNotificaNickname;
		this.usuarioNotificadoNickname = usuarioNotificadoNickname;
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
	public String getUsuarioNotificaNickname() {
		return usuarioNotificaNickname;
	}
	public void setUsuarioNotificaNickname(String usuarioNotificaNickname) {
		this.usuarioNotificaNickname = usuarioNotificaNickname;
	}
	public String getUsuarioNotificadoNickname() {
		return usuarioNotificadoNickname;
	}
	public void setUsuarioNotificadoNickname(String usuarioNotificadoNickname) {
		this.usuarioNotificadoNickname = usuarioNotificadoNickname;
	}
	
	
}
