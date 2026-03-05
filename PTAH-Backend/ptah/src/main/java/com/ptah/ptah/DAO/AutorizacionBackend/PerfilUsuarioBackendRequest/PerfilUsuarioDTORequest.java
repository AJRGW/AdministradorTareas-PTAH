package com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest;

import com.ptah.ptah.DAO.AutorizacionBackend.AutorizacionDAO;

public class PerfilUsuarioDTORequest {
	private Long idPerfilUsuario;
	private String nombre;
	private String apellido1;
	private String apellido2;
	private String dni;
	private String ciudadResidencia;
	private String domicilio;
	private String puestoTrabajo;
	private String modalidadTrabajo;
	private String foto;
	private String extension;
	private AutorizacionDAO autorizacionBackend;
	
	public PerfilUsuarioDTORequest() {}

	public PerfilUsuarioDTORequest(Long idPerfilUsuario, String nombre, String apellido1, String apellido2, String dni, String ciudadResidencia, String domicilio, String puestoTrabajo, String modalidadTrabajo, String foto, String extension, AutorizacionDAO autorizacionBackend) {
		this.idPerfilUsuario = idPerfilUsuario;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.dni = dni;
		this.ciudadResidencia = ciudadResidencia;
		this.domicilio = domicilio;
		this.puestoTrabajo = puestoTrabajo;
		this.modalidadTrabajo = modalidadTrabajo;
		this.extension = extension;
		this.foto = foto;
    	this.autorizacionBackend = autorizacionBackend;
	}
	
	
	
	public Long getIdPerfilUsuario() {
		return idPerfilUsuario;
	}
	public void setIdPerfilUsuario(Long idPerfilUsuario) {
		this.idPerfilUsuario = idPerfilUsuario;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido1() {
		return apellido1;
	}
	public void setApellido1(String apellido1) {
		this.apellido1 = apellido1;
	}
	public String getApellido2() {
		return apellido2;
	}
	public void setApellido2(String apellido2) {
		this.apellido2 = apellido2;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getCiudadResidencia() {
		return ciudadResidencia;
	}
	public void setCiudadResidencia(String ciudadResidencia) {
		this.ciudadResidencia = ciudadResidencia;
	}
	public String getDomicilio() {
		return domicilio;
	}
	public void setDomicilio(String domicilio) {
		this.domicilio = domicilio;
	}
	public String getPuestoTrabajo() {
		return puestoTrabajo;
	}
	public void setPuestoTrabajo(String puestoTrabajo) {
		this.puestoTrabajo = puestoTrabajo;
	}
	public String getModalidadTrabajo() {
		return modalidadTrabajo;
	}
	public void setModalidadTrabajo(String modalidadTrabajo) {
		this.modalidadTrabajo = modalidadTrabajo;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public String getFoto() {
		return foto;
	}
	public void setFoto(String foto) {
		this.foto = foto;
	}
	
	public void setAutorizacionBackend(AutorizacionDAO autorizacionBackend) { this.autorizacionBackend = autorizacionBackend; }
	public AutorizacionDAO getAutorizacionBackend() { return this.autorizacionBackend; }
}
