package com.ptah.ptah.DTO;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.ptah.ptah.Model.UserModel;

import jakarta.persistence.Column;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class MensajesDTO {
	private Long idMensaje;
	private UserModel remitente;
	private UserModel destinatario;
	private String contenido;
	private LocalDateTime fechaMensaje;
	
	/**
	 * CONSTRUCTOR
	 */
	public MensajesDTO() {}
	public MensajesDTO(Long idMensaje, UserModel remitente, UserModel destinatario, LocalDateTime fechaMensaje, String contenido) {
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