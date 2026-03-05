package com.ptah.ptah.DTO.Filtros;

import java.time.LocalDateTime;

import com.ptah.ptah.Model.UserModel;

public class MensajesFiltrosDTO {
	private String remitenteNickname;
	private String destinatarioNickname;
	private String contenido;
	
	/**
	 * CONSTRUCTOR
	 */
	public MensajesFiltrosDTO() {}
	public MensajesFiltrosDTO(String remitenteNickname, String destinatarioNickname, String contenido) {
		this.remitenteNickname = remitenteNickname;
		this.destinatarioNickname = destinatarioNickname;
		this.contenido = contenido;
	}
	public String getRemitenteNickname() {
		return remitenteNickname;
	}
	public void setRemitenteNickname(String remitenteNickname) {
		this.remitenteNickname = remitenteNickname;
	}
	public String getDestinatarioNickname() {
		return destinatarioNickname;
	}
	public void setDestinatarioNickname(String destinatarioNickname) {
		this.destinatarioNickname = destinatarioNickname;
	}
	public String getContenido() {
		return contenido;
	}
	public void setContenido(String contenido) {
		this.contenido = contenido;
	}
	
}
