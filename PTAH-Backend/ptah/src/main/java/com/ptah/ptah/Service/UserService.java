package com.ptah.ptah.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.UsuarioDAO;
import com.ptah.ptah.DAO.AutorizacionBackend.UserAutorizacionBackendRequest.UsuarioDTORequest;
import com.ptah.ptah.DTO.Filtros.UsuarioFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.UserModel;

@Service
public interface UserService {
	UserModel getUserModelByNickname(String nickname);
	UsuarioFiltrosDTO getUsuarioFiltrosDTOByNickname(String nickname)  throws Exception;
	
	GenericResponse insertarUsuario(UsuarioDTORequest usuarioDTORequest) throws Exception;
	GenericResponse modificarUsuario(UsuarioDTORequest usuarioDTORequest) throws Exception;
	GenericResponse eliminarUsuario(String nicknameParam) throws Exception;
	
	List<UserModel> getAllUsers();
	List<UsuarioYperfilUsuarioInfoFiltrosDTO> getFilterUsers(String nombre, String apellidos, String nickname, String email, Long idRol);
	
	List<UsuarioYperfilUsuarioInfoFiltrosDTO> getAllUsersCargaMenosPesada();
	List<UsuarioYperfilUsuarioInfoFiltrosDTO> getUsersByNicknameCargaMenosPesada(String nickname);
	List<UsuarioYperfilUsuarioInfoFiltrosDTO> busquedaLikeUsersByNicknameCargaMenosPesada(String nickname);
	
}
