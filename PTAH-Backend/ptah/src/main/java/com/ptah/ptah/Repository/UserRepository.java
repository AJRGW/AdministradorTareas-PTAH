package com.ptah.ptah.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.DTO.Filtros.UsuarioFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.UserModel;

@Repository
public interface UserRepository extends JpaRepository<UserModel, Long>{
	
	@Query("SELECT u FROM UserModel u WHERE u.id_user = :id_user")
	List<UserModel> getUserById(@Param("id_user") Long id_user);
	
	@Query("SELECT u FROM UserModel u WHERE u.nickname = :nickname")
	List<UserModel> getByNickname(@Param("nickname") String nickname);
	
	@Query("SELECT u FROM UserModel u WHERE u.email = :email")
	List<UserModel> getByEmail(@Param("email") String email);
	
	@Query("SELECT new com.ptah.ptah.DTO.Filtros.UsuarioFiltrosDTO(u.id_user, u.nombre, u.apellidos, u.nickname, u.password, u.email, u.rol.idRol) "
		+  "FROM UserModel u "
		+  "WHERE u.nickname = :nickname")
	List<UsuarioFiltrosDTO> getUsuarioFiltrosDTOByNickname(@Param("nickname") String nickname);
	
	@Query("SELECT new com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO(um.id_user, um.nickname, um.email, "
    		+     "um.perfilUsuarioModel.nombre, um.perfilUsuarioModel.apellido1, um.perfilUsuarioModel.apellido2, um.perfilUsuarioModel.dni, "
    		+     "um.perfilUsuarioModel.ciudadResidencia, um.perfilUsuarioModel.puestoTrabajo, um.perfilUsuarioModel.domicilio, "
    		+     "um.perfilUsuarioModel.modalidadTrabajo, um.perfilUsuarioModel.foto.idFoto, um.perfilUsuarioModel.foto.extension, um.rol.name) "
    	 + "FROM UserModel um "
    	 + "WHERE um.nickname LIKE %:nickname% AND um.nombre LIKE %:nombre% AND um.apellidos LIKE %:apellidos% AND um.email LIKE %:email% AND (:idRol IS NULL OR um.rol.idRol = :idRol)" )
    List<UsuarioYperfilUsuarioInfoFiltrosDTO> busquedaAvanzadaUsuariosConFiltros(@Param("nombre") String nombre,
                                                        @Param("apellidos") String apellidos,
                                                        @Param("nickname") String nickname,
                                                        @Param("email") String email,
                                                        @Param("idRol") Long idRol);
    
    @Query("SELECT new com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO(um.id_user, um.nickname, um.email, "
    		+     "um.perfilUsuarioModel.nombre, um.perfilUsuarioModel.apellido1, um.perfilUsuarioModel.apellido2, um.perfilUsuarioModel.dni, "
    		+     "um.perfilUsuarioModel.ciudadResidencia, um.perfilUsuarioModel.puestoTrabajo, um.perfilUsuarioModel.domicilio, "
    		+     "um.perfilUsuarioModel.modalidadTrabajo, um.perfilUsuarioModel.foto.idFoto, um.perfilUsuarioModel.foto.extension, um.rol.name) "
    	 + "FROM UserModel um "
    	 + "WHERE um.nickname = :nickname")
    List<UsuarioYperfilUsuarioInfoFiltrosDTO> getUsersByNicknameCargaMenosPesada(@Param("nickname") String nickname);
    
    @Query("SELECT new com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO(um.id_user, um.nickname, um.email, "
    		+     "um.perfilUsuarioModel.nombre, um.perfilUsuarioModel.apellido1, um.perfilUsuarioModel.apellido2, um.perfilUsuarioModel.dni, "
    		+     "um.perfilUsuarioModel.ciudadResidencia, um.perfilUsuarioModel.puestoTrabajo, um.perfilUsuarioModel.domicilio, "
    		+     "um.perfilUsuarioModel.modalidadTrabajo, um.perfilUsuarioModel.foto.idFoto, um.perfilUsuarioModel.foto.extension, um.rol.name) "
    	 + "FROM UserModel um")
    List<UsuarioYperfilUsuarioInfoFiltrosDTO> getAllUsersCargaMenosPesada();
    
    @Query("SELECT new com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO(um.id_user, um.nickname, um.email, "
    		+     "um.perfilUsuarioModel.nombre, um.perfilUsuarioModel.apellido1, um.perfilUsuarioModel.apellido2, um.perfilUsuarioModel.dni, "
    		+     "um.perfilUsuarioModel.ciudadResidencia, um.perfilUsuarioModel.puestoTrabajo, um.perfilUsuarioModel.domicilio, "
    		+     "um.perfilUsuarioModel.modalidadTrabajo, um.perfilUsuarioModel.foto.idFoto, um.perfilUsuarioModel.foto.extension, um.rol.name) "
    	 + "FROM UserModel um "
    	 + "WHERE um.nickname LIKE %:nickname%")
    List<UsuarioYperfilUsuarioInfoFiltrosDTO> busquedaLikeUsersByNicknameCargaMenosPesada(@Param("nickname") String nickname);
    
}
