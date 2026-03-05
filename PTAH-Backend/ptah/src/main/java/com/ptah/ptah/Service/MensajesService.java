package com.ptah.ptah.Service;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DTO.Filtros.MensajesFiltrosDTO;

@Service
public interface MensajesService {
	GenericResponse enviarMensaje(MensajesFiltrosDTO mensajesFiltrosDTO);
}
