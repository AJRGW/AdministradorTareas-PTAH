package com.ptah.ptah.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO;
import com.ptah.ptah.Repository.NotificacionesRepository;
import com.ptah.ptah.Service.NotificacionesService;

@Service
public class NotificacionesServiceImpl implements NotificacionesService{

	@Autowired
	NotificacionesRepository notificacionesRepository;
	
	@Override
	public List<NotificacionesFiltrosDTO> obtenerSolicitudesAmistadEnviadasPorUsuario(String nicknameUsuario) {
		// TODO Auto-generated method stub
		return this.notificacionesRepository.obtenerNotificacionesSolicitudAmistadEnviadasPorUsuario(nicknameUsuario);
	}
	
	@Override
	public List<NotificacionesFiltrosDTO> obtenerSolicitudesAmistadRecibidasPorUsuario(String nicknameUsuario) {
		// TODO Auto-generated method stub
		return this.notificacionesRepository.obtenerNotificacionesSolicitudAmistadRecibidasPorUsuario(nicknameUsuario);
	}
}
