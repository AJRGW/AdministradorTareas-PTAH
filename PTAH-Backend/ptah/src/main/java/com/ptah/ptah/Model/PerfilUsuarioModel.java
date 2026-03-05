package com.ptah.ptah.Model;

import org.springframework.lang.Nullable;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "PERFIL_USUARIO")
public class PerfilUsuarioModel {
	@Id
	@Column(name = "ID_PERFIL_USUARIO")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idPerfilUsuario;
	
	@Column(name = "NOMBRE")
	private String nombre;
	
	@Column(name = "APELLIDO1")
	private String apellido1;
	
	@Column(name = "APELLIDO2")
	private String apellido2;

	@Column(name = "DNI")
	private String dni;
	
	@Column(name = "CIUDAD_RESIDENCIA")
	private String ciudadResidencia;
	
	@Column(name = "DOMICILIO")
	private String domicilio;
	
	@Column(name = "PUESTO_TRABAJO")
	private String puestoTrabajo;
	
	@Column(name = "MODALIDAD_TRABAJO")
	private String modalidadTrabajo;
	
	@OneToOne
	@JoinColumn(name = "USUARIO", nullable = false)
	private UserModel usuario;
	
	@OneToOne(cascade = CascadeType.ALL)
	@JoinColumn(name = "FOTO", nullable = false)
	private FotoModel foto;
	
	public PerfilUsuarioModel() {}
	public PerfilUsuarioModel(Long idPerfilUsuario, String nombre, String apellido1, String apellido2, String dni, String ciudadResidencia, String domicilio, String puestoTrabajo, String modalidadTrabajo, UserModel usuario, FotoModel foto) {
		this.idPerfilUsuario = idPerfilUsuario;
		this.nombre = nombre;
		this.apellido1 = apellido1;
		this.apellido2 = apellido2;
		this.dni = dni;
		this.ciudadResidencia = ciudadResidencia;
		this.domicilio = domicilio;
		this.puestoTrabajo = puestoTrabajo;
		this.modalidadTrabajo = modalidadTrabajo;
		this.usuario = usuario;
		this.foto = foto;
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
	public UserModel getUsuario() {
		return usuario;
	}
	public void setUsuario(UserModel usuario) {
		this.usuario = usuario;
	}
	public FotoModel getFoto() {
		return foto;
	}
	public void setFoto(FotoModel foto) {
		this.foto = foto;
	}
	
	
	
}
