package com.ptah.ptah.DTO.Filtros;

import java.util.Set;

import com.ptah.ptah.Model.FotoModel;
import com.ptah.ptah.Model.ListaAmigosModel;
import com.ptah.ptah.Model.PerfilUsuarioModel;
import com.ptah.ptah.Model.RolModel;
import com.ptah.ptah.Model.UserModel;

public class UsuarioYperfilUsuarioInfoFiltrosDTO {
	private Long id_user;
	private String nickname;
	private String email;
    private String nombre;
	private String apellido1;
	private String apellido2;
	private String dni;
	private String ciudadResidencia;
	private String domicilio;
	private String puestoTrabajo;
	private String modalidadTrabajo;
	private Long idFoto;
	private String extension;
	private String rolName;
	
	/**
	 * CONSTRUCTOR
	 */
	public UsuarioYperfilUsuarioInfoFiltrosDTO() {}
	public UsuarioYperfilUsuarioInfoFiltrosDTO(Long id_user, String nickname, String email, String nombre, String apellido1, String apellido2, 
			String dni, String ciudadResidencia, String domicilio, String puestoTrabajo, String modalidadTrabajo,
			Long idFoto, String extension, String rolName) {
		this.id_user = id_user;
		this.nickname = nickname;
		this.email = email;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.dni = dni;
		this.ciudadResidencia = ciudadResidencia;
		this.domicilio = domicilio;
		this.puestoTrabajo = puestoTrabajo;
		this.modalidadTrabajo = modalidadTrabajo;
		this.idFoto = idFoto;
		this.extension = extension;
		this.rolName = rolName;
	}
	
	public Long getId_user() {
		return id_user;
	}
	public void setId_user(Long id_user) {
		this.id_user = id_user;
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
	public Long getIdFoto() {
		return idFoto;
	}
	public void setIdFoto(Long idFoto) {
		this.idFoto = idFoto;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public String getRolName() {
		return rolName;
	}
	public void setRolName(String rolName) {
		this.rolName = rolName;
	}
	
}
