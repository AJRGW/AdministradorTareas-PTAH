package com.ptah.ptah.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO;

@Service
public interface NotificacionesService {
	List<NotificacionesFiltrosDTO> obtenerSolicitudesAmistadEnviadasPorUsuario(String nicknameUsuario);
	List<NotificacionesFiltrosDTO> obtenerSolicitudesAmistadRecibidasPorUsuario(String nicknameUsuario);
	
}
