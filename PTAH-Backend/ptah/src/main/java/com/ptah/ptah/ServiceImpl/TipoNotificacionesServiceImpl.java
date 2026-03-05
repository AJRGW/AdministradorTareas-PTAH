package com.ptah.ptah.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.Model.TipoNotificacionesModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.TipoNotificacionesRepository;
import com.ptah.ptah.Service.TipoNotificacionesService;

@Service
public class TipoNotificacionesServiceImpl implements TipoNotificacionesService{

	@Autowired
	TipoNotificacionesRepository tipoNotificacionesRepository;
	
	@Override
	public TipoNotificacionesModel obtenerTipoNotificacionesById(Long idTipoNotificacion) {
		// TODO Auto-generated method stub
		List<TipoNotificacionesModel> listTipoNotificaciones = this.tipoNotificacionesRepository.findAll();
		if(listTipoNotificaciones.size() < 1) {
			return null;
		}else {
			for(int i = 0; i < listTipoNotificaciones.size(); i++) {
				if(listTipoNotificaciones.get(i).getIdTipoNotificacion() == idTipoNotificacion) {
					return listTipoNotificaciones.get(i);
				}
			}
			return null;
		}
	}

}
