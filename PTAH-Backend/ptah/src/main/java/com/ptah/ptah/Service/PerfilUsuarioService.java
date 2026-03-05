package com.ptah.ptah.Service;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.PerfilUsuarioDAO;
import com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest.PerfilUsuarioDTORequest;
import com.ptah.ptah.DAO.clasesPDFRequest.PerfilUsuarioPDFRequest;
import com.ptah.ptah.Model.PerfilUsuarioModel;

@Service
public interface PerfilUsuarioService {
	PerfilUsuarioDAO getPerfilUsuarioModelByNickname(String nickname);
	
	GenericResponse modificarPerfilUsuario(PerfilUsuarioDTORequest perfilUsuarioDTORequest);
}
