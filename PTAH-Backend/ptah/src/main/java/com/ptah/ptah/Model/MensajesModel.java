package com.ptah.ptah.Model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "MENSAJES")
public class MensajesModel {
	@Id
	@Column(name = "ID_MENSAJE")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idMensaje;
	
	@ManyToOne
	@JoinColumn(name = "REMITENTE", nullable = false)
	@JsonIgnore
	private UserModel remitente;
	
	@ManyToOne
	@JoinColumn(name = "DESTINATARIO", nullable = false)
	@JsonIgnore
	private UserModel destinatario;
	
	@Column(name = "CONTENIDO")
	private String contenido;
	
	@Column(name = "FECHA_MENSAJE")
	private LocalDateTime fechaMensaje;
	
	/**
	 * CONSTRUCTOR
	 */
	public MensajesModel() {}
	public MensajesModel(Long idMensaje, UserModel remitente, UserModel destinatario, LocalDateTime fechaMensaje, String contenido) {
		this.idMensaje = idMensaje;
		this.remitente = remitente;
		this.destinatario = destinatario;
		this.fechaMensaje = fechaMensaje;
		this.contenido = contenido;
	}
	public Long getIdMensaje() {
		return idMensaje;
	}
	public void setIdMensaje(Long idMensaje) {
		this.idMensaje = idMensaje;
	}
	public UserModel getRemitente() {
		return remitente;
	}
	public void setRemitente(UserModel remitente) {
		this.remitente = remitente;
	}
	public UserModel getDestinatario() {
		return destinatario;
	}
	public void setDestinatario(UserModel destinatario) {
		this.destinatario = destinatario;
	}
	public String getContenido() {
		return contenido;
	}
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}
	public LocalDateTime getFechaMensaje() {
		return fechaMensaje;
	}
	public void setFechaMensaje(LocalDateTime fechaMensaje) {
		this.fechaMensaje = fechaMensaje;
	}
	
	
}