package com.ptah.ptah.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ptah.ptah.DTO.Filtros.RolFiltrosDTO;
import com.ptah.ptah.Model.RolModel;

@Service
public interface RolService {
	List<RolFiltrosDTO> obtainAll();
}
