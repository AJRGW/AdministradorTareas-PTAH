package com.ptah.ptah.Controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.DTO.RolDTO;
import com.ptah.ptah.DTO.Filtros.RolFiltrosDTO;
import com.ptah.ptah.Model.RolModel;
import com.ptah.ptah.Service.RolService;

@RestController
@RequestMapping("/ptah/rol")
public class RolController {
	@Autowired
	private RolService rolService;
	
	@GetMapping("/all")
    public List<RolFiltrosDTO> obtainAll() {
        try{
        	return rolService.obtainAll();
        }catch(Exception e) {
    		//System.err.println("ERROR on RolController:obtainAll(): \n ");
    		//e.printStackTrace();
    		return null;
    	}
    }
	
	
	
	//METHODS TO CONVERT MODEL ON DTO ON DAO
	private List<RolDTO> convertListRolModelToDTO(List<RolModel> listRolModel){
	   	List<RolDTO> listRolDTO = new ArrayList<RolDTO>();
	   	for(int i = 0; i < listRolModel.size(); i++) {
	   		RolModel roli = listRolModel.get(i);
	   		RolDTO rolDTOi = new RolDTO();
	   		rolDTOi.setIdRol(roli.getIdRol());
	   		rolDTOi.setName(roli.getName());
	   		rolDTOi.setDescription(roli.getDescription());
	   		rolDTOi.setUsers(roli.getUsers());
	   		listRolDTO.add(rolDTOi);
	   	}
	   	return listRolDTO;
	}
}
