package com.ptah.ptah.DTO;

import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.ptah.ptah.Model.NotificacionesModel;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

public class TipoNotificacionesDTO {
	private Long idTipoNotificacion;
	private String name;
	private String description;
    private Set<NotificacionesModel> notificaciones;
	
	/**
	 * CONSTRUCTOR
	 */
	public TipoNotificacionesDTO() {}
	public TipoNotificacionesDTO(Long idTipoNotificacion, String name, String description, Set<NotificacionesModel> notificaciones) {
		this.idTipoNotificacion = idTipoNotificacion;
		this.name = name;
		this.description = description;
		this.notificaciones = notificaciones;
	}
	
	/**
	 * GETTERS 
	*/
	public Long getIdTipoNotificacion() {return this.idTipoNotificacion;}
	public String getName() {return this.name;}
	public String getDescription() {return this.description;}
	public Set<NotificacionesModel> getNotificaciones(){ return this.notificaciones; }
	
	/**
	 * SETTERS 
	*/
	public void setIdTipoNotificacion(Long idTipoNotificacion) {this.idTipoNotificacion = idTipoNotificacion;}
	public void setName(String name) {this.name = name;}
	public void setDescription(String description) {this.description = description;}
	public void setNotificaciones(Set<NotificacionesModel> notificaciones) { this.notificaciones = notificaciones; }
}