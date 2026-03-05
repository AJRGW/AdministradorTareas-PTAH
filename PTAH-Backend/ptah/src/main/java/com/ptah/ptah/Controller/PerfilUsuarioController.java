package com.ptah.ptah.Controller;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Optional;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.ComprobarLoginBackend.ComprobarLoginBackend;
import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.PerfilUsuarioDAO;
import com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest.ObtenerFotoPerfilDTORequest;
import com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest.ObtenerPerfilUsuarioDTORequest;
import com.ptah.ptah.DAO.AutorizacionBackend.PerfilUsuarioBackendRequest.PerfilUsuarioDTORequest;
import com.ptah.ptah.DAO.clasesPDFRequest.BusquedaAvanzadaUsuarioPDFRequest;
import com.ptah.ptah.DAO.clasesPDFRequest.PerfilUsuarioPDFRequest;
import com.ptah.ptah.DTO.PerfilUsuarioDTO;
import com.ptah.ptah.DTO.UserDTO;
import com.ptah.ptah.Excel.PerfilUsuarioExcel;
import com.ptah.ptah.Model.FotoModel;
import com.ptah.ptah.Model.PerfilUsuarioModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.PDFs.PerfilUsuarioPDF;
import com.ptah.ptah.Repository.FotoRepository;
import com.ptah.ptah.Service.PerfilUsuarioService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ptah/perfilUsuario")
public class PerfilUsuarioController {
	@Autowired
	PerfilUsuarioService perfilUsuarioService;
	
	@Autowired
	FotoRepository fotoRepository;
	
	@Autowired
	PerfilUsuarioPDF perfilUsuarioPDF;
	
	@Autowired
	PerfilUsuarioExcel perfilUsuarioExcel;
	
	@Autowired
	ComprobarLoginBackend comprobarLoginBackend;
	
	@PostMapping("/obtenerPerfilUsuarioByNickname")
    public ResponseEntity<PerfilUsuarioDAO> obtenerPerfilUsuarioByNickname(@RequestBody ObtenerPerfilUsuarioDTORequest obtenerPerfilUsuarioDTORequest) throws Exception {
		
		//System.out.println(nickname);
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(obtenerPerfilUsuarioDTORequest.getAutorizacionBackend());
		
		if(loginCorrecto) {
	        try{
	        	PerfilUsuarioDAO perfilUsuarioModel = this.perfilUsuarioService.getPerfilUsuarioModelByNickname(obtenerPerfilUsuarioDTORequest.getNickname());
	        	if(perfilUsuarioModel == null) {
	        		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(null);  
	        	}
	        	
	        	//PerfilUsuarioDTO perfilUserDTO = this.convertPerfilUsuarioModelToDTO(perfilUsuarioModel);
	        	return ResponseEntity.ok(perfilUsuarioModel);
	        }catch(Exception e) {
	    		System.err.println("ERROR on PerfilUsuarioController:getPerfilUserByNickname(String nickname): \n ");
	    		e.printStackTrace();
	    		return null;
	    	}
		}else {
        	//LUEGO CAMBIAR
        	return null;
        }
    }


	@PostMapping("/modificarPerfilUsuario")
    public ResponseEntity<GenericResponse> modificarUsuario(@RequestBody PerfilUsuarioDTORequest perfilUsuarioDTORequest) throws Exception {
		//System.out.println(perfilUsuarioDAO.getFoto());
		//System.out.println(perfilUsuarioDAO.getNombre());
		//System.out.println(perfilUsuarioDAO.getApellido1());
		//System.out.println(perfilUsuarioDAO.getApellido2());
		
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(perfilUsuarioDTORequest.getAutorizacionBackend());
		
		if(loginCorrecto) {
			GenericResponse genericResponse = this.perfilUsuarioService.modificarPerfilUsuario(perfilUsuarioDTORequest);
			
			/**
			 if(genericResponse.getMessage().contains("ERROR")) {
			 
	            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
	                    .body(genericResponse);        	
	        }else {
	            return ResponseEntity.ok(genericResponse);
	        }
	        */
			return ResponseEntity.ok(genericResponse);
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new GenericResponse(false, "Ha habido algún error en la modificación de usuarios, si persiste el error contacte con el servicio técnico."));
		}
	}
	
	//POR BORRAR?
	@GetMapping("/foto/{idFoto}")
	public ResponseEntity<byte[]> getFoto(@PathVariable Long idFoto) {
		
	    Optional<FotoModel> optFoto = fotoRepository.findById(idFoto);
	    if (!optFoto.isPresent()) {
	        return ResponseEntity.notFound().build();
	    }
	    FotoModel foto = optFoto.get();
	    String contentType = foto.getExtension(); // 'image/png', etc.
	    if(!foto.getExtension().equals("-1")) {
	    	return ResponseEntity.ok()
	            .contentType(MediaType.parseMediaType(contentType))
	            .body(foto.getFoto());
	    }else {
	    	return ResponseEntity.badRequest()
	    			.body(null);
	    }
	}
	
	@PostMapping("/fotoPerfil")
	public ResponseEntity<byte[]> getFoto(@RequestBody ObtenerFotoPerfilDTORequest obtenerFotoPerfilDTORequest) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(obtenerFotoPerfilDTORequest.getAutorizacionBackend());
		
		if(loginCorrecto) {
		    Optional<FotoModel> optFoto = fotoRepository.findById(obtenerFotoPerfilDTORequest.getIdFoto());
		    if (!optFoto.isPresent()) {
		        return ResponseEntity.notFound().build();
		    }
		    FotoModel foto = optFoto.get();
		    String contentType = foto.getExtension(); // 'image/png', etc.
		    if(!foto.getExtension().equals("-1")) {
		    	return ResponseEntity.ok()
		            .contentType(MediaType.parseMediaType(contentType))
		            .body(foto.getFoto());
		    }else {
		    	return ResponseEntity.badRequest()
		    			.body(null);
		    }
		}else {
	    	return ResponseEntity.badRequest()
	    			.body(null);
	    }
	}
	
	@PostMapping("/exportTablaPDF")
	public ResponseEntity<String> exportPDFPerfilUsuario(@RequestBody PerfilUsuarioPDFRequest perfilUsuarioPDFRequest, HttpServletResponse response) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(perfilUsuarioPDFRequest.getAutorizacionBackend());
		
		if(loginCorrecto) {
			byte[] pdfBytes = this.perfilUsuarioPDF.perfilUsuarioPDF(perfilUsuarioPDFRequest);
	
		    // Configurar la respuesta HTTP
		    response.setContentType("application/pdf");
		    response.setHeader("Content-Disposition", "attachment; filename=\"perfilUsuario-"+perfilUsuarioPDFRequest.getNicknamePerfilUsuarioPDF()+".pdf\"");
		    response.setContentLength(pdfBytes.length);
	
		    // Escribir los bytes en la salida
		    response.getOutputStream().write(pdfBytes);
		    response.getOutputStream().flush();
		    return ResponseEntity.ok("OK");
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ERROR: Si persiste el error contacte con el servicio técnico.");
		}
	}
	
	@PostMapping("/exportTablaExcel")
	public ResponseEntity<String> exportExcelTablaPerfilUsuario(@RequestBody PerfilUsuarioPDFRequest perfilUsuarioPDFRequest, HttpServletResponse response) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(perfilUsuarioPDFRequest.getAutorizacionBackend());
		
		if(loginCorrecto) {
			byte[] excelBytes = this.perfilUsuarioExcel.perfilUsuarioExcel(perfilUsuarioPDFRequest);
	
			response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
		    response.setHeader("Content-Disposition", "attachment; filename=\"usuarios.xlsx\"");
		    response.setContentLength(excelBytes.length);
	
		    response.getOutputStream().write(excelBytes);
		    response.getOutputStream().flush();
		    return ResponseEntity.ok("OK");
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("ERROR: Si persiste el error contacte con el servicio técnico.");
		}
	}
}
