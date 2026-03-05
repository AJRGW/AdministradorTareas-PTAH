package com.ptah.ptah.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.ListaAmigosDAO;
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;
import com.ptah.ptah.DAO.clasesPaginacion.ListadoAmigosPaginacionDAO;
import com.ptah.ptah.DAO.clasesPaginacion.UsuarioPaginacionDAO;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionDefaultRequest;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionListaAmigosRequest;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionUsuariosRequest;
import com.ptah.ptah.DTO.ListaAmigosDTO;
import com.ptah.ptah.DTO.UserDTO;
import com.ptah.ptah.DTO.Filtros.MensajesFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.ListaAmigosModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Service.ListaAmigosService;

@RestController
@RequestMapping("/ptah/listaAmigos")
public class ListaAmigosController {
	
	@Autowired
	ListaAmigosService listaAmigosService;
	
	@PostMapping("/paginacionListadoAmigos")
	public ListadoAmigosPaginacionDAO paginacionListadoAmigos(@RequestBody PaginacionListaAmigosRequest paginacionListaAmigosRequest) {
		
		int page = paginacionListaAmigosRequest.getPage();
		int size = paginacionListaAmigosRequest.getSize();
		String nickname = paginacionListaAmigosRequest.getNickname();
		
		List<UsuarioYperfilUsuarioInfoFiltrosDTO> listaAmigos = this.listaAmigosService.getListaAmigosByNicknameCargaMenosPesada(nickname);
		int start = page * size;
	    int end = Math.min(start + size, listaAmigos.size());
	    if(listaAmigos.size() <= size) {
	        return new ListadoAmigosPaginacionDAO(listaAmigos, listaAmigos.size());		
		}else {
	        List<UsuarioYperfilUsuarioInfoFiltrosDTO> contenido = listaAmigos.subList(start, end);
		    return new ListadoAmigosPaginacionDAO(contenido, listaAmigos.size());		
		}
	}
	
	@PostMapping("/enviarPeticionAmistad")
	public GenericResponse enviarPeticionAmistad(@RequestBody ListaAmigosDAO listaAmigosDAO) {
		GenericResponse genericResponse = this.listaAmigosService.mandarPeticionAmistad(listaAmigosDAO);
		
		return genericResponse;
	}
	
	@PostMapping("/aceptarPeticionAmistad")
	public GenericResponse aceptarPeticionAmistad(@RequestBody ListaAmigosDAO listaAmigosDAO) {
		GenericResponse genericResponse = this.listaAmigosService.aceptarPeticionAmistad(listaAmigosDAO);
		
		return genericResponse;
	}
	
	@PostMapping("/getListadoAmigos")
	public ListadoAmigosPaginacionDAO getListadoAmigos(@RequestBody ListaAmigosDAO listaAmigosDAO) {
		
		String nickname = listaAmigosDAO.getNicknameUsuarioMandaPeticionAmistad();
		
		List<UsuarioYperfilUsuarioInfoFiltrosDTO> listaAmigos = this.listaAmigosService.getListaAmigosByNicknameCargaMenosPesada(nickname);
		return new ListadoAmigosPaginacionDAO(listaAmigos, listaAmigos.size());
	}
	
	
	//////////////////////////////////////////////////////////////////////////////////
	//METHODS TO CONVERT MODEL ON DTO ON DAO
	private List<ListaAmigosDTO> convertListListaAmigosModelToDTO(List<ListaAmigosModel> listListaAmigosModel){
		List<ListaAmigosDTO> listListaAmigosDTO = new ArrayList<ListaAmigosDTO>();
		for(int i = 0; i < listListaAmigosModel.size(); i++) {
			ListaAmigosModel listaAmigosModeli = listListaAmigosModel.get(i);
			ListaAmigosDTO listaAmigosDTOi = new ListaAmigosDTO();
			listaAmigosDTOi.setIdListaAmigos(listaAmigosModeli.getIdListaAmigos());
			listaAmigosDTOi.setUsuario(listaAmigosModeli.getUsuario());
			listaAmigosDTOi.setAmigo(listaAmigosModeli.getAmigo());
			listListaAmigosDTO.add(listaAmigosDTOi);
		}
		return listListaAmigosDTO;
	}
	
	private ListaAmigosDTO convertListaAmigosModelToDTO(ListaAmigosModel listListaAmigosModel){
		ListaAmigosModel listaAmigosModeli = listListaAmigosModel;
		ListaAmigosDTO listaAmigosDTOi = new ListaAmigosDTO();
		listaAmigosDTOi.setIdListaAmigos(listaAmigosModeli.getIdListaAmigos());
		listaAmigosDTOi.setUsuario(listaAmigosModeli.getUsuario());
		listaAmigosDTOi.setAmigo(listaAmigosModeli.getAmigo());
		return listaAmigosDTOi;
	}
}
