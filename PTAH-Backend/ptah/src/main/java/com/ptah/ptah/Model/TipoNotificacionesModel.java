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
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "TIPO_NOTIFICACIONES")
public class TipoNotificacionesModel {
	@Id
	@Column(name = "ID_TIPO_NOTIFICACION")
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idTipoNotificacion;
	
	@Column(name = "NAME")
	private String name;
	
	@Column(name = "DESCRIPTION")
	private String description;
	
	@OneToMany(mappedBy = "tipoNotificacion", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private Set<NotificacionesModel> notificaciones;
	
	/**
	 * CONSTRUCTOR
	 */
	public TipoNotificacionesModel() {}
	public TipoNotificacionesModel(Long idTipoNotificacion, String name, String description, Set<NotificacionesModel> notificaciones) {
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
