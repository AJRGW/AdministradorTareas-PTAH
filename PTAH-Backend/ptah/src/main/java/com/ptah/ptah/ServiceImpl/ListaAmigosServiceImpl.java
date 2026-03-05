package com.ptah.ptah.ServiceImpl;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.ListaAmigosDAO;
import com.ptah.ptah.DTO.Filtros.MensajesFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.ListaAmigosModel;
import com.ptah.ptah.Model.MensajesModel;
import com.ptah.ptah.Model.NotificacionesModel;
import com.ptah.ptah.Model.TipoNotificacionesModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.ListaAmigosRepository;
import com.ptah.ptah.Repository.MensajesRepository;
import com.ptah.ptah.Repository.NotificacionesRepository;
import com.ptah.ptah.Service.ListaAmigosService;
import com.ptah.ptah.Service.TipoNotificacionesService;
import com.ptah.ptah.Service.UserService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

@Service
public class ListaAmigosServiceImpl implements ListaAmigosService{

	@Autowired
	ListaAmigosRepository listaAmigosRepository;
	
	@Autowired
	TipoNotificacionesService tipoNotificacionesService;
	
	@Autowired
	UserService userService;
	
	@Autowired
	NotificacionesRepository notificacionesRepository;
	
	@Autowired
	MensajesRepository mensajesRepository;
	
	@Override
	public List<ListaAmigosModel> getListaAmigosModelByNickname(String nickname) {
		// TODO Auto-generated method stub
		return this.listaAmigosRepository.getListaAmigosByNickname(nickname);
	}
	
	@Override
	public List<UsuarioYperfilUsuarioInfoFiltrosDTO> getListaAmigosByNicknameCargaMenosPesada(String nickname){
		return this.listaAmigosRepository.getAmigosByNicknameCargaMenosPesada(nickname);
	}

	@Override
	public GenericResponse mandarPeticionAmistad(ListaAmigosDAO listaAmigosDAO) {
		String nicknameUsuarioMandaPeticionAmistad = listaAmigosDAO.getNicknameUsuarioMandaPeticionAmistad();
		String nicknameUsuarioRecibePeticionAmistad = listaAmigosDAO.getNicknameUsuarioRecibePeticionAmistad();
		
		UserModel userNotifica = null;
		UserModel userNotificado = null;
		TipoNotificacionesModel tipoNotificacionesModel = null;
		
		boolean success = true;
		String message = "ERROR: No se ha podido mandar la petición de amistad.\n";
		
		
		try {
			userNotifica = this.userService.getUserModelByNickname(nicknameUsuarioMandaPeticionAmistad);
		}catch(Exception e) {
			success = false;
			message += "       - Error al obtener el usuario que notifica.";
		}
		try {
			userNotificado = this.userService.getUserModelByNickname(nicknameUsuarioRecibePeticionAmistad);
		}catch(Exception e) {
			success = false;
			message += "       - Error al obtener el usuario que es notificado.";
		}
		try {
			tipoNotificacionesModel = this.tipoNotificacionesService.obtenerTipoNotificacionesById(1l);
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
			}catch(Exception e) {
				success = false;
				message += "      - Error al crear la notificacion de solicitud de amistad.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;
			}
			GenericResponse genericResponse = new GenericResponse(success,"OK: Solicitud enviada con éxito.");
			return genericResponse;
		}
	}
	
	@Override
	public GenericResponse aceptarPeticionAmistad(ListaAmigosDAO listaAmigosDAO) {
		String nicknameMandaPeticion = listaAmigosDAO.getNicknameUsuarioMandaPeticionAmistad();
		String nicknameRecibePeticion = listaAmigosDAO.getNicknameUsuarioRecibePeticionAmistad();
		
		boolean success = true;
		String message = "ERROR: No se ha podido aceptar la solicitud de amistad.\n";
		
		try {
			UserModel userManda = this.userService.getUserModelByNickname(nicknameMandaPeticion);
			UserModel userRecibe = this.userService.getUserModelByNickname(nicknameRecibePeticion);
			ListaAmigosModel lamManda = new ListaAmigosModel();
			ListaAmigosModel lamRecibe = new ListaAmigosModel();
			
			try {
				lamManda.setUsuario(userManda);
				lamManda.setAmigo(userRecibe);	
				this.listaAmigosRepository.save(lamManda);
			}catch(Exception e) {
				success = false;
				message += "      - Ha surgido un error interno a la hora de aceptar la solicitud de amistad.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;	
			}
			
			try {
				lamRecibe.setUsuario(userRecibe);
				lamRecibe.setAmigo(userManda);
				this.listaAmigosRepository.save(lamRecibe);
			}catch(Exception e) {
				this.listaAmigosRepository.delete(lamManda);
				success = false;
				message += "      - Ha surgido un error interno a la hora de aceptar la solicitud de amistad.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;	
			}
			
			List<NotificacionesModel> notificacionManda = this.notificacionesRepository.obtenerNotificacionAmistadConcreta(nicknameMandaPeticion,nicknameRecibePeticion);
			List<NotificacionesModel> notificacionRecibe = this.notificacionesRepository.obtenerNotificacionAmistadConcreta(nicknameMandaPeticion,nicknameRecibePeticion);
			
			try {
				if(notificacionManda.size() > 0) {
					this.notificacionesRepository.delete(notificacionManda.get(0));
				}
			}catch(Exception e) {
				this.listaAmigosRepository.delete(lamManda);
				this.listaAmigosRepository.delete(lamRecibe);
				success = false;
				message += "      - Ha surgido un error interno a la hora de aceptar la solicitud de amistad.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;	
			}
			
			try {
				if(notificacionRecibe.size() > 0) {
					this.notificacionesRepository.delete(notificacionRecibe.get(0));
				}
			}catch(Exception e) {
				this.listaAmigosRepository.delete(lamManda);
				this.listaAmigosRepository.delete(lamRecibe);
				this.notificacionesRepository.save(notificacionManda.get(0));
				success = false;
				message += "      - Ha surgido un error interno a la hora de aceptar la solicitud de amistad.";
				GenericResponse genericResponse = new GenericResponse(success, message);
				return genericResponse;	
			}
		}catch(Exception e) {
			success = false;
			message += "      - Ha surgido un error interno a la hora de aceptar la solicitud de amistad.";
			GenericResponse genericResponse = new GenericResponse(success, message);
			return genericResponse;
		}
		success = true;
		message = "OK: Se ha aceptado la solicitud de amistad con exito. Ahora eres amigo de " + nicknameMandaPeticion;
		GenericResponse genericResponse = new GenericResponse(success, message);
		return genericResponse;
	}
}
