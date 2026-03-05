package com.ptah.ptah.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO;
import com.ptah.ptah.Model.NotificacionesModel;
import com.ptah.ptah.Model.TipoNotificacionesModel;

@Repository
public interface NotificacionesRepository extends JpaRepository<NotificacionesModel, Long>{

	@Query("SELECT new com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO(n.idNotificaciones, n.usuarioNotifica.nickname, n.usuarioNotificado.nickname, n.fechaCreacion, n.notificacionVista, n.parametrosNotificacion) "
		+  "FROM NotificacionesModel n "
		+  "WHERE n.tipoNotificacion.idTipoNotificacion = 1 AND n.usuarioNotifica.nickname = :nickname ")
	List<NotificacionesFiltrosDTO> obtenerNotificacionesSolicitudAmistadEnviadasPorUsuario(@Param("nickname") String nickname);
	
	@Query("SELECT new com.ptah.ptah.DTO.Filtros.NotificacionesFiltrosDTO(n.idNotificaciones, n.usuarioNotifica.nickname, n.usuarioNotificado.nickname, n.fechaCreacion, n.notificacionVista, n.parametrosNotificacion) "
			+  "FROM NotificacionesModel n "
			+  "WHERE n.tipoNotificacion.idTipoNotificacion = 1 AND n.usuarioNotificado.nickname = :nickname ")
	List<NotificacionesFiltrosDTO> obtenerNotificacionesSolicitudAmistadRecibidasPorUsuario(@Param("nickname") String nickname);
	
	@Query("SELECT n "
		+  "FROM NotificacionesModel n "
		+  "WHERE n.tipoNotificacion.idTipoNotificacion = 1 AND n.usuarioNotifica.nickname = :nicknameMandaSolicitudAmistad AND n.usuarioNotificado.nickname = :nicknameRecibeSolicitudAmistad")
	List<NotificacionesModel> obtenerNotificacionAmistadConcreta(@Param("nicknameMandaSolicitudAmistad") String nicknameMandaSolicitudAmistad,
																 @Param("nicknameRecibeSolicitudAmistad") String nicknameRecibeSolicitudAmistad);
}
