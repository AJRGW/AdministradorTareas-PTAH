package com.ptah.ptah.Controller;

import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.DAO.clasesPaginacion.ListadoAmigosPaginacionDAO;
import com.ptah.ptah.DAO.clasesPaginacion.NotificacionesPaginacionDAO;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionListaAmigosRequest;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionNotificacionesRequest;
import com.ptah.ptah.DTO.ListaAmigosDTO;
import com.ptah.ptah.DTO.UserDTO;
import com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO;
import com.ptah.ptah.Model.ListaAmigosModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Service.NotificacionesService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

@RestController
@RequestMapping("/ptah/notificaciones")
public class NotificacionesController {

	@Autowired
	NotificacionesService notificacionesService;
	
	@GetMapping("/obtenerNotificacionesEnviadasAmistad")
	public ResponseEntity< List<NotificacionesFiltrosDTO> > obtenerSolicitudesAmistadEnviadasPorUsuario(@RequestParam String nickname){
		try{
        	List<NotificacionesFiltrosDTO> solicitudesAmistadEnviadas = this.notificacionesService.obtenerSolicitudesAmistadEnviadasPorUsuario(nickname);
        	if(solicitudesAmistadEnviadas == null) {
        		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(null);  
        	}
        	return ResponseEntity.ok(solicitudesAmistadEnviadas);
        }catch(Exception e) {
    		//System.err.println("ERROR on RolController:obtainAll(): \n ");
    		//e.printStackTrace();
    		return null;
    	}
	}
	
	@GetMapping("/obtenerNotificacionesRecibidasAmistad")
	public ResponseEntity< List<NotificacionesFiltrosDTO> > obtenerSolicitudesAmistadRecibidasPorUsuario(@RequestParam String nickname){
		try{
        	List<NotificacionesFiltrosDTO> solicitudesAmistadEnviadas = this.notificacionesService.obtenerSolicitudesAmistadRecibidasPorUsuario(nickname);
        	if(solicitudesAmistadEnviadas == null) {
        		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(null);  
        	}
        	return ResponseEntity.ok(solicitudesAmistadEnviadas);
        }catch(Exception e) {
    		//System.err.println("ERROR on RolController:obtainAll(): \n ");
    		//e.printStackTrace();
    		return null;
    	}
	}
	
	@PostMapping("/paginacionSolicitudesAmistad")
	public NotificacionesPaginacionDAO paginacionSolicitudesAmistad(@RequestBody PaginacionNotificacionesRequest paginacionNotificacionesRequest) {
		
		int page = paginacionNotificacionesRequest.getPage();
		int size = paginacionNotificacionesRequest.getSize();
		String nickname = paginacionNotificacionesRequest.getNickname();
		
		List<NotificacionesFiltrosDTO> listaSolicitudesAmistad = this.notificacionesService.obtenerSolicitudesAmistadEnviadasPorUsuario(nickname);
		int start = page * size;
	    int end = Math.min(start + size, listaSolicitudesAmistad.size());
	    if(listaSolicitudesAmistad.size() <= size) {
	        return new NotificacionesPaginacionDAO(listaSolicitudesAmistad, listaSolicitudesAmistad.size());		
		}else {
	        List<NotificacionesFiltrosDTO> contenido = listaSolicitudesAmistad.subList(start, end);
		    return new NotificacionesPaginacionDAO(contenido, listaSolicitudesAmistad.size());		
		}
	}
}
