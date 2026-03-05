package com.ptah.ptah.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.Model.PerfilUsuarioModel;
import com.ptah.ptah.Model.UserModel;

@Repository
public interface PerfilUsuarioRepository extends JpaRepository<PerfilUsuarioModel, Long>{
	@Query(value="SELECT * FROM ptah.perfil_usuario pu WHERE pu.usuario = :idUsuario",nativeQuery = true)
	List<PerfilUsuarioModel> getByUsuario(@Param("idUsuario") String idUsuario);
}
