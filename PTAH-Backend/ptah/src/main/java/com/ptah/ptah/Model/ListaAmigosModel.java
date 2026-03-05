package com.ptah.ptah.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "LISTA_AMIGOS")
public class ListaAmigosModel {
	@Id
	@Column(name = "ID_LISTA_AMIGOS")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idListaAmigos;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "USUARIO", nullable = false)
	@JsonIgnore
	private UserModel usuario;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "AMIGO", nullable = false)
	@JsonIgnore
	private UserModel amigo;
	
	public ListaAmigosModel() {}
	public ListaAmigosModel(Long idListaAmigos, UserModel usuario, UserModel amigo) {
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
