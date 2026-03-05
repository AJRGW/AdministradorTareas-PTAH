package com.ptah.ptah.Controller;

import java.util.ArrayList;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ptah.ptah.ComprobarLoginBackend.ComprobarLoginBackend;
import com.ptah.ptah.DAO.GenericResponse;
import com.ptah.ptah.DAO.LoginRequest;
import com.ptah.ptah.DAO.LoginResponse;
import com.ptah.ptah.DAO.PerfilUsuarioDAO;
import com.ptah.ptah.DAO.UsuarioDAO;
import com.ptah.ptah.DAO.AutorizacionBackend.UserAutorizacionBackendRequest.ObtenerUsuarioByNicknameRequest;
import com.ptah.ptah.DAO.AutorizacionBackend.UserAutorizacionBackendRequest.UsuarioDTORequest;
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;
import com.ptah.ptah.DAO.clasesPDFRequest.BusquedaAvanzadaUsuarioPDFRequest;
import com.ptah.ptah.DAO.clasesPaginacion.UsuarioPaginacionDAO;
import com.ptah.ptah.DAO.clasesPaginacion.UsuariosCargaMenosPesadaPaginacionDAO;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionListaAmigosRequest;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionUsuariosRequest;
import com.ptah.ptah.DTO.RolDTO;
import com.ptah.ptah.DTO.UserDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioFiltrosDTO;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Excel.BusquedaAvanzadaUsuariosExcel;
import com.ptah.ptah.Model.RolModel;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.PDFs.BusquedaAvanzadaUsuariosPDF;
import com.ptah.ptah.Service.UserService;
import com.ptah.ptah.cryptoUtil.CryptoUtil;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@RestController
@RequestMapping("/ptah/usuario")
public class UserController {
	
	@Autowired
	UserService userService;
	
	@Autowired
	BusquedaAvanzadaUsuariosPDF busquedaAvanzadaUsuariosPDF;
	
	@Autowired
	BusquedaAvanzadaUsuariosExcel busquedaAvanzadaUsuariosExcel;
	
	@Autowired
	ComprobarLoginBackend comprobarLoginBackend;
	
	@PostMapping("/insertarUsuario")
    public ResponseEntity<GenericResponse> insertarUsuario(@RequestBody UsuarioDTORequest usuarioDTORequest) throws Exception {
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(usuarioDTORequest.getAutorizacionBackend());
		if(loginCorrecto) {
			GenericResponse genericResponse = this.userService.insertarUsuario(usuarioDTORequest);
			return ResponseEntity.ok(genericResponse);
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		}
	}
	
	@PostMapping("/obtenerUsuarioPorNickname")
    public ResponseEntity<UsuarioFiltrosDTO> getUsuarioFiltrosDTOByNickname(@RequestBody ObtenerUsuarioByNicknameRequest obtenerUsuarioByNicknameRequest) throws Exception {
		
        boolean loginCorrect = this.comprobarLoginBackend.comprobarLoginBackend(obtenerUsuarioByNicknameRequest.getAutorizacionBackend());
        if(loginCorrect) {
			try{
				UsuarioFiltrosDTO userModel = this.userService.getUsuarioFiltrosDTOByNickname(obtenerUsuarioByNicknameRequest.getNickname());
	        	if(userModel == null) {
	        		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);  
	        	}
	        	return ResponseEntity.ok(userModel);
	        }catch(Exception e) {
	    		return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
	    	}
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		}
    }
	
	@PostMapping("/modificarUsuario")
    public ResponseEntity<GenericResponse> modificarUsuario(@RequestBody UsuarioDTORequest usuarioDTORequest) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(usuarioDTORequest.getAutorizacionBackend());
		if(loginCorrecto) {
			GenericResponse genericResponse = this.userService.modificarUsuario(usuarioDTORequest);
			return ResponseEntity.ok(genericResponse);
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		}
    }
	
	/**
	@GetMapping("/allUsers")
	public ResponseEntity<List<UserDTO>> allUsers(){
		List<UserModel> users = this.userService.getAllUsers();
		return ResponseEntity.ok(this.convertListUserModelToDTO(users));
	}
	*/
	
	@PostMapping("/eliminarUsuario")
    public ResponseEntity<GenericResponse> eliminarUsuario(@RequestBody ObtenerUsuarioByNicknameRequest obtenerUsuarioByNicknameRequest) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(obtenerUsuarioByNicknameRequest.getAutorizacionBackend());
		if(loginCorrecto) {
			GenericResponse genericResponse = this.userService.eliminarUsuario(obtenerUsuarioByNicknameRequest.getNickname());
			return ResponseEntity.ok(genericResponse);
		}else {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
		}
    }
	
	@PostMapping("/paginacionUsuarios")
	public UsuariosCargaMenosPesadaPaginacionDAO paginacionUsuarios(@RequestBody PaginacionUsuariosRequest paginacionUsuariosRequest) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(paginacionUsuariosRequest.getAutorizacionBackend());
		if(loginCorrecto) {
			int page = paginacionUsuariosRequest.getPage();
			int size = paginacionUsuariosRequest.getSize();
			BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios = paginacionUsuariosRequest.getBusquedaAvanzadaUsuarios();
			
			String nombre = busquedaAvanzadaUsuarios.getNombre();
			String apellidos = busquedaAvanzadaUsuarios.getApellidos();
			String nickname = busquedaAvanzadaUsuarios.getNickname();
			String email = busquedaAvanzadaUsuarios.getEmail();
			Long idRol = busquedaAvanzadaUsuarios.getIdRol();
			//System.out.println("idRol en paginacionUsuarios:UserController -> " + idRol);
			if(nombre.equals("") && apellidos.equals("") && nickname.equals("") && email.equals("") && idRol == null) {
				List<UsuarioYperfilUsuarioInfoFiltrosDTO> users = this.userService.getAllUsersCargaMenosPesada();
				int start = page * size;
		        int end = Math.min(start + size, users.size());
		        if(users.size() <= size) {
		            return new UsuariosCargaMenosPesadaPaginacionDAO(users, users.size());		
				}else {
		            List<UsuarioYperfilUsuarioInfoFiltrosDTO> contenido = users.subList(start, end);
			        return new UsuariosCargaMenosPesadaPaginacionDAO(contenido, users.size());		
			    }
		    }else {
				List<UsuarioYperfilUsuarioInfoFiltrosDTO> users = this.userService.getFilterUsers(nombre, apellidos, nickname, email, idRol);
				int start = page * size;
		        int end = Math.min(start + size, users.size());
		        if(users.size() <= size) {
		            return new UsuariosCargaMenosPesadaPaginacionDAO(users, users.size());		
				}else {
		            List<UsuarioYperfilUsuarioInfoFiltrosDTO> contenido = users.subList(start, end);
			        return new UsuariosCargaMenosPesadaPaginacionDAO(contenido, users.size());		
			    }
			}
		}else {
			return null;
		}
	}
	
	@PostMapping("/exportTablaPDF")
	public ResponseEntity<String> exportPDFTablaUsuariosBusquedaAvanzada(@RequestBody BusquedaAvanzadaUsuarioPDFRequest busquedaAvanzadaUsuarioPDFRequest, HttpServletResponse response) throws Exception {
		
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(busquedaAvanzadaUsuarioPDFRequest.getAutorizacionBackend());
		if(loginCorrecto) {
			byte[] pdfBytes = this.busquedaAvanzadaUsuariosPDF.busquedaAvanzadaUsuariosPDF(busquedaAvanzadaUsuarioPDFRequest);
	
		    // Configurar la respuesta HTTP
		    response.setContentType("application/pdf");
		    response.setHeader("Content-Disposition", "attachment; filename=\"usuarios.pdf\"");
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
	public ResponseEntity<String> exportExcelTablaUsuariosBusquedaAvanzada(@RequestBody BusquedaAvanzadaUsuarioPDFRequest busquedaAvanzadaUsuarioPDFRequest, HttpServletResponse response) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(busquedaAvanzadaUsuarioPDFRequest.getAutorizacionBackend());
		if(loginCorrecto) {
			byte[] excelBytes = this.busquedaAvanzadaUsuariosExcel.busquedaAvanzadaExcel(busquedaAvanzadaUsuarioPDFRequest);
			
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
	
	@PostMapping("/paginacionUsuariosExplorer")
	public UsuariosCargaMenosPesadaPaginacionDAO paginacionUsuariosExplorer(@RequestBody PaginacionListaAmigosRequest paginacionListaAmigosRequest) throws Exception {
		
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(paginacionListaAmigosRequest.getAutorizacionBackend());
		if(loginCorrecto) {
			int page = paginacionListaAmigosRequest.getPage();
			int size = paginacionListaAmigosRequest.getSize();
			String nickname = paginacionListaAmigosRequest.getNickname();
			
			if(nickname.equals("")) {
				List<UsuarioYperfilUsuarioInfoFiltrosDTO> users = this.userService.getAllUsersCargaMenosPesada();
				int start = page * size;
		        int end = Math.min(start + size, users.size());
		        if(users.size() <= size) {
		            return new UsuariosCargaMenosPesadaPaginacionDAO(users, users.size());		
				}else {
		            List<UsuarioYperfilUsuarioInfoFiltrosDTO> contenido = users.subList(start, end);
			        return new UsuariosCargaMenosPesadaPaginacionDAO(contenido, users.size());		
			    }
		    }else {
				List<UsuarioYperfilUsuarioInfoFiltrosDTO> users = this.userService.busquedaLikeUsersByNicknameCargaMenosPesada(nickname);
				int start = page * size;
		        int end = Math.min(start + size, users.size());
		        if(users.size() <= size) {
		            return new UsuariosCargaMenosPesadaPaginacionDAO(users, users.size());		
				}else {
		            List<UsuarioYperfilUsuarioInfoFiltrosDTO> contenido = users.subList(start, end);
			        return new UsuariosCargaMenosPesadaPaginacionDAO(contenido, users.size());		
			    }
			}	
		}else {
			System.out.println("Intengo de usar el backend sin credenciales correctas.");
			return null;
		}
	}
	
	@PostMapping("/obtenerUsuarioFiltrosByNickname")
    public ResponseEntity<UsuarioYperfilUsuarioInfoFiltrosDTO> obtenerUserCargaMenosPesada(@RequestBody ObtenerUsuarioByNicknameRequest obtenerUsuarioByNicknameRequest) throws Exception {
		//System.out.println(nickname);
		boolean loginCorrecto = this.comprobarLoginBackend.comprobarLoginBackend(obtenerUsuarioByNicknameRequest.getAutorizacionBackend());
		if(loginCorrecto) {
	        try{
	        	List<UsuarioYperfilUsuarioInfoFiltrosDTO> perfilUsuarioModel = this.userService.getUsersByNicknameCargaMenosPesada(obtenerUsuarioByNicknameRequest.getNickname());
	        	if(perfilUsuarioModel == null) {
	        		return ResponseEntity.status(HttpStatus.BAD_REQUEST)
	                        .body(null);  
	        	}
	        	
	        	//PerfilUsuarioDTO perfilUserDTO = this.convertPerfilUsuarioModelToDTO(perfilUsuarioModel);
	        	return ResponseEntity.ok(perfilUsuarioModel.get(0));
	        }catch(Exception e) {
	    		//System.err.println("ERROR on UserController:obtenerUserCargaMenosPesada(String nickname): \n ");
	    		//e.printStackTrace();
	    		return null;
	    	}
        }else {
        	return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
        }
    }
}
