package com.ptah.ptah.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DTO.Filtros.MensajesFiltrosDTO;
import com.ptah.ptah.Service.MensajesService;

@RestController
@RequestMapping("/ptah/mensajes")
public class MensajesController {

	@Autowired
	MensajesService mensajesService;
	
	@PostMapping("/enviarMensaje")
	public GenericResponse enviarMensaje(@RequestBody MensajesFiltrosDTO mensajesFiltrosDTO) {
		GenericResponse genericResponse = this.mensajesService.enviarMensaje(mensajesFiltrosDTO);
		
		return genericResponse;
	}
}
