package com.ptah.ptah.Service;

import org.springframework.stereotype.Service;

import com.ptah.ptah.Model.TipoNotificacionesModel;

@Service
public interface TipoNotificacionesService {
	TipoNotificacionesModel obtenerTipoNotificacionesById(Long idTipoNotificacion);
}
