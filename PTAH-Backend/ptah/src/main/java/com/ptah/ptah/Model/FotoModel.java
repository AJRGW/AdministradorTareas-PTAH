package com.ptah.ptah.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Lob;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="FOTO")
public class FotoModel {
	@Id
	@Column(name = "ID_FOTO")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long idFoto;
	
	@Lob
	@Column(name = "FOTO", columnDefinition = "MEDIUMBLOB")
	private byte[] foto;
	
	@Column(name = "EXTENSION")
	private String extension;
	
	@OneToOne(mappedBy = "foto", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JsonIgnore
    private PerfilUsuarioModel perfilUsuarioModel;
	
	public FotoModel() {}
	public FotoModel(Long idFoto, byte[] foto, String extension, PerfilUsuarioModel perfilUsuarioModel) {
		this.idFoto = idFoto;
		this.foto = foto;
		this.extension = extension;
		this.perfilUsuarioModel = perfilUsuarioModel;
	}
	public Long getIdFoto() {
		return idFoto;
	}
	public void setIdFoto(Long idFoto) {
		this.idFoto = idFoto;
	}
	public byte[] getFoto() {
		return foto;
	}
	public void setFoto(byte[] foto) {
		this.foto = foto;
	}
	public String getExtension() {
		return extension;
	}
	public void setExtension(String extension) {
		this.extension = extension;
	}
	public PerfilUsuarioModel getPerfilUsuarioModel() {
		return perfilUsuarioModel;
	}
	public void setPerfilUsuarioModel(PerfilUsuarioModel perfilUsuarioModel) {
		this.perfilUsuarioModel = perfilUsuarioModel;
	}
	
	
	
}
