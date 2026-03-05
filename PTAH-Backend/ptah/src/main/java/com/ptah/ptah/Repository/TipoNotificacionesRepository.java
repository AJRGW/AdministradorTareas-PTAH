package com.ptah.ptah.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.Model.TipoNotificacionesModel;
import com.ptah.ptah.Model.UserModel;

@Repository
public interface TipoNotificacionesRepository extends JpaRepository<TipoNotificacionesModel, Long>{

	@Query("SELECT u FROM TipoNotificacionesModel u WHERE u.idTipoNotificacion = :idTipoNotificacion")
	List<TipoNotificacionesModel> tipoNotificacionesById(@Param("idTipoNotificacion") Long idTipoNotificacion);
}
