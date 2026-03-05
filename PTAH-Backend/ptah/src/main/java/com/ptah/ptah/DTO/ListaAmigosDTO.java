package com.ptah.ptah.DTO;

import com.ptah.ptah.Model.UserModel;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

public class ListaAmigosDTO {
	private Long idListaAmigos;
	private UserModel usuario;
	private UserModel amigo;
	
	public ListaAmigosDTO() {}
	public ListaAmigosDTO(Long idListaAmigos, UserModel usuario, UserModel amigo) {
		this.idListaAmigos = idListaAmigos;
		this.usuario = usuario;
		this.amigo = amigo;
	}
	public Long getIdListaAmigos() {
		return idListaAmigos;
	}
	public void setIdListaAmigos(Long idListaAmigos) {
		this.idListaAmigos = idListaAmigos;
	}
	public UserModel getUsuario() {
		return usuario;
	}
	public void setUsuario(UserModel usuario) {
		this.usuario = usuario;
	}
	public UserModel getAmigo() {
		return amigo;
	}
	public void setAmigo(UserModel amigo) {
		this.amigo = amigo;
	}
	
}
