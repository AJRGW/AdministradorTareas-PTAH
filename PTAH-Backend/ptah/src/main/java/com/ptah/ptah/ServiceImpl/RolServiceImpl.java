package com.ptah.ptah.ServiceImpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ptah.ptah.DTO.Filtros.RolFiltrosDTO;
import com.ptah.ptah.Model.RolModel;
import com.ptah.ptah.Repository.RolRepository;
import com.ptah.ptah.Service.RolService;

@Service
public class RolServiceImpl implements RolService{
	@Autowired
	RolRepository rolRepository;
	
	@Override
	public List<RolFiltrosDTO> obtainAll(){
		try{
			return rolRepository.getAllRolFiltrosDTO();
		}catch(Exception e) {
    		//System.err.println("ERROR on RolServiceImpl:obtainAll(): \n ");
    		//e.printStackTrace();
    		return null;
    	}
	}
}
