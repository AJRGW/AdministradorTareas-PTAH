package com.ptah.ptah.DTO;

import com.ptah.ptah.Model.PerfilUsuarioModel;

public class FotoDTO {
	private Long idFoto;
	private byte[] foto;
	private String extension;
    private PerfilUsuarioModel perfilUsuarioModel;

	
	public FotoDTO() {}
	public FotoDTO(Long idFoto, byte[] foto, String extension, PerfilUsuarioModel perfilUsuarioModel) {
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
