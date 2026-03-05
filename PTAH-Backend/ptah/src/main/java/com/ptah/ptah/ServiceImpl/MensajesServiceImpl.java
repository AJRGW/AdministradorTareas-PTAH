package com.ptah.ptah.ServiceImpl;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DTO.Filtros.MensajesFiltrosDTO;
import com.ptah.ptah.Model.MensajesModel;
import com.ptah.ptah.Model.NotificacionesModel;
import com.ptah.ptah.Model.TipoNotificacionesModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.MensajesRepository;
import com.ptah.ptah.Repository.NotificacionesRepository;
import com.ptah.ptah.Service.MensajesService;
import com.ptah.ptah.Service.TipoNotificacionesService;
import com.ptah.ptah.Service.UserService;

@Service
public class MensajesServiceImpl implements MensajesService{
	@Autowired
	UserService userService;
	
	@Autowired
	TipoNotificacionesService tipoNotificacionesService;
	
	@Autowired
	NotificacionesRepository notificacionesRepository;
	
	@Autowired
	MensajesRepository mensajesRepository;
	
	@Override
	public GenericResponse enviarMensaje(MensajesFiltrosDTO mensajesFiltrosDTO) {
		String remitenteNickname = mensajesFiltrosDTO.getRemitenteNickname();
		String destinatarioNickname = mensajesFiltrosDTO.getDestinatarioNickname();
		
		UserModel userNotifica = null;
		UserModel userNotificado = null;
		TipoNotificacionesModel tipoNotificacionesModel = null;
		
		boolean success = true;
		String message = "ERROR: No se ha podido mandar la petición de amistad.\n";
		
		
		try {
			userNotifica = this.userService.getUserModelByNickname(remitenteNickname);
		}catch(Exception e) {
			success = false;
			message += "       - Error al obtener el usuario que envia el mensaje.";
		}
		try {
			userNotificado = this.userService.getUserModelByNickname(destinatarioNickname);
		}catch(Exception e) {
			success = false;
			message += "       - Error al obtener el usuario que recibe el mensaje.";
		}
		try {
			tipoNotificacionesModel = this.tipoNotificacionesService.obtenerTipoNotificacionesById(2l);
		}catch(Exception e) {
			success = false;
			message += "       - Error al obtener el tipo de notificación.";
		}
		
		if(!success) {
			GenericResponse genericResponse = new GenericResponse(success,message);
			return genericResponse;
		}else {
			NotificacionesModel notificaciones = new NotificacionesModel();
			LocalDateTime localDateActual = LocalDateTime.now();
			notificaciones.setFechaCreacion(localDateActual);
			notificaciones.setNotificacionVista("No");
			notificaciones.setUsuarioNotifica(userNotifica);
			notificaciones.setUsuarioNotificado(userNotificado);
			notificaciones.setTipoNotificacion(tipoNotificacionesModel);
			notificaciones.setParametrosNotificacion("Status:ENVIADA");
			try {
				this.notificacionesRepository.save(notificaciones);
				
				try{
					MensajesModel mensaje = new MensajesModel();
					mensaje.setRemitente(userNotifica);
					mensaje.setDestinatario(userNotificado);
					mensaje.setFechaMensaje(localDateActual);
					mensaje.setContenido(mensajesFiltrosDTO.getContenido());
					this.mensajesRepository.save(mensaje);
				}catch(Exception e) {
					this.notificacionesRepository.delete(notificaciones);
					success = false;
					message += "      - Error al crear el mensaje.";
					GenericResponse genericResponse = new GenericResponse(success, message);
					return genericResponse;
				}
				
			}catch(Exception e) {
				success = false;
				message += "      - Error al crear la notificacion de enviar mensaje.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;
			}
			GenericResponse genericResponse = new GenericResponse(success,"OK: Solicitud enviada con éxito.");
			return genericResponse;
		}
	}
}
