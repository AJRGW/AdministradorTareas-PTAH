package com.ptah.ptah.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.ListaAmigosDAO;
import com.ptah.ptah.DTO.Filtros.MensajesFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.ListaAmigosModel;

@Service
public interface ListaAmigosService {
	List<ListaAmigosModel> getListaAmigosModelByNickname(String nickname);
	List<UsuarioYperfilUsuarioInfoFiltrosDTO> getListaAmigosByNicknameCargaMenosPesada(String nickname);
	
	GenericResponse mandarPeticionAmistad(ListaAmigosDAO listaAmigosDAO);
	
	GenericResponse aceptarPeticionAmistad(ListaAmigosDAO listaAmigosDAO);
	
}
