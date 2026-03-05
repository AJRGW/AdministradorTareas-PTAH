package com.ptah.ptah.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.ptah.ptah.DTO.Filtros.RolFiltrosDTO;
import com.ptah.ptah.Model.RolModel;

@Repository
public interface RolRepository extends JpaRepository<RolModel, Long>{
	Optional<RolModel> findByIdRol(Long idRol);
	
	@Query("SELECT r FROM RolModel r WHERE r.idRol = :idRol")
	List<RolModel> getRolByIdRol(@Param("idRol") Long idRol);
	
	@Query("SELECT new com.ptah.ptah.DTO.Filtros.RolFiltrosDTO(r.idRol, r.name, r.description) "
		+  "FROM RolModel r")
	List<RolFiltrosDTO> getAllRolFiltrosDTO();
}
