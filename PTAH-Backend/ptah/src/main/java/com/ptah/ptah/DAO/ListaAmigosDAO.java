package com.ptah.ptah.DAO;

public class ListaAmigosDAO {
	private String nicknameUsuarioMandaPeticionAmistad;
	private String nicknameUsuarioRecibePeticionAmistad;
	
	public ListaAmigosDAO() {}
	public ListaAmigosDAO(String nicknameUsuarioMandaPeticionAmistad, String nicknameUsuarioRecibePeticionAmistad) {
		this.nicknameUsuarioMandaPeticionAmistad = nicknameUsuarioMandaPeticionAmistad;
		this.nicknameUsuarioRecibePeticionAmistad = nicknameUsuarioRecibePeticionAmistad;
	}
	public String getNicknameUsuarioMandaPeticionAmistad() {
		return nicknameUsuarioMandaPeticionAmistad;
	}
	public void setNicknameUsuarioMandaPeticionAmistad(String nicknameUsuarioMandaPeticionAmistad) {
		this.nicknameUsuarioMandaPeticionAmistad = nicknameUsuarioMandaPeticionAmistad;
	}
	public String getNicknameUsuarioRecibePeticionAmistad() {
		return nicknameUsuarioRecibePeticionAmistad;
	}
	public void setNicknameUsuarioRecibePeticionAmistad(String nicknameUsuarioRecibePeticionAmistad) {
		this.nicknameUsuarioRecibePeticionAmistad = nicknameUsuarioRecibePeticionAmistad;
	}
	
	
}
