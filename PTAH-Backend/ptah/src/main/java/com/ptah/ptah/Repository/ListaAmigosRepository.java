package com.ptah.ptah.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.ListaAmigosModel;
import com.ptah.ptah.Model.UserModel;

@Repository
public interface ListaAmigosRepository extends JpaRepository<ListaAmigosModel, Long>{
	@Query("SELECT lam FROM ListaAmigosModel lam, UserModel um WHERE um.nickname = :nickname AND lam.usuario.id_user = um.id_user")
	List<ListaAmigosModel> getListaAmigosByNickname(@Param("nickname") String nickname);
	
	@Query("SELECT new com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO(lam.amigo.id_user, lam.amigo.nickname, lam.amigo.email, "
    		+     "lam.amigo.perfilUsuarioModel.nombre, lam.amigo.perfilUsuarioModel.apellido1, lam.amigo.perfilUsuarioModel.apellido2, lam.amigo.perfilUsuarioModel.dni, "
    		+     "lam.amigo.perfilUsuarioModel.ciudadResidencia, lam.amigo.perfilUsuarioModel.puestoTrabajo, lam.amigo.perfilUsuarioModel.domicilio, "
    		+     "lam.amigo.perfilUsuarioModel.modalidadTrabajo, lam.amigo.perfilUsuarioModel.foto.idFoto, lam.amigo.perfilUsuarioModel.foto.extension, lam.amigo.rol.name) "
    	 + "FROM ListaAmigosModel lam "
    	 + "WHERE lam.usuario.nickname = :nickname")
    List<UsuarioYperfilUsuarioInfoFiltrosDTO> getAmigosByNicknameCargaMenosPesada(@Param("nickname") String nickname);
	
	
}
