package com.ptah.ptah.Excel;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;
import com.ptah.ptah.DAO.clasesPDFRequest.BusquedaAvanzadaUsuarioPDFRequest;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Service.UserService;

@Component
public class BusquedaAvanzadaUsuariosExcel {

	@Autowired
	UserService userService;
	
	public byte[] busquedaAvanzadaExcel(BusquedaAvanzadaUsuarioPDFRequest busquedaAvanzadaUsuarioPDFRequest) throws IOException, URISyntaxException {
        // Crear el libro de Excel
        XSSFWorkbook workbook = new XSSFWorkbook();
        // Crear la hoja
        XSSFSheet sheet = workbook.createSheet("Busqueda avanzada de usuarios");
        
        String nicknameUserGeneraPDF = busquedaAvanzadaUsuarioPDFRequest.getNicknameUserGeneraPDF();
		BusquedaAvanzadaUsuariosDAO busquedaAvanzadaUsuarios = busquedaAvanzadaUsuarioPDFRequest.getBusquedaAvanzadaUsuarios();
		//PRIMERO LA BUSQUEDA DE LOS USUARIOS, EL LISTADO
		String nombre = busquedaAvanzadaUsuarios.getNombre();
		String apellidos = busquedaAvanzadaUsuarios.getApellidos();
		String nickname = busquedaAvanzadaUsuarios.getNickname();
		String email = busquedaAvanzadaUsuarios.getEmail();
		Long idRol = busquedaAvanzadaUsuarios.getIdRol();
		
		UserModel userGeneraPDF = this.userService.getUserModelByNickname(nicknameUserGeneraPDF);
		String tituloDocumento = "LISTADO BUSQUEDA AVANZADA DE USUARIOS";
		String nicknameEmpleadoGeneraPDF = userGeneraPDF.getNickname() + " (" + userGeneraPDF.getNombre() + " " + userGeneraPDF.getApellidos() + ")";
		String rolEmpleadoGeneraPDF = userGeneraPDF.getRol().getName();
		String emailEmpleadoGeneraPDF = userGeneraPDF.getEmail();
		String tipoDocumentoGenerado = "";
		List<UsuarioYperfilUsuarioInfoFiltrosDTO> usersTable = null;
		if(nombre.equals("") && apellidos.equals("") && nickname.equals("") && email.equals("") && idRol == null) {
			usersTable = this.userService.getAllUsersCargaMenosPesada();
			tipoDocumentoGenerado = "Listado de todos los usuarios";
		}else {
			usersTable = this.userService.getFilterUsers(nombre, apellidos, nickname, email, idRol);
			tipoDocumentoGenerado = "Listado de usuarios con filtros: nombre("+nombre+"), apellidos("+apellidos+"), nickname("+nickname+"), email("+email+"), idRol("+idRol+")";
		}
        EncabezadosExcel encabezadosExcel = new EncabezadosExcel(tituloDocumento, nicknameEmpleadoGeneraPDF, rolEmpleadoGeneraPDF, emailEmpleadoGeneraPDF, tipoDocumentoGenerado);
        encabezadosExcel.setEncabezadosExcel(workbook, sheet);
        
        int filaFinalCabecera = encabezadosExcel.getFilaFinCabecera();
        
        // Crear encabezados
        Row headerRow = sheet.createRow(filaFinalCabecera + 1);
        String[] columnas = {"Nickname", "Nombre", "Email"};
        for (int i = 0; i < columnas.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columnas[i]);
            // Opcional: aplicar estilos a los encabezados
            XSSFCellStyle style = workbook.createCellStyle();
            XSSFFont font = workbook.createFont();
            font.setBold(true);
            style.setFont(font);
            
            cell.setCellStyle(style);
        }

        // Agregar datos
        int rowNum = filaFinalCabecera + 2;
        for (int i = 0; i < usersTable.size(); i++) {
            Row row = sheet.createRow(rowNum++);
            UsuarioYperfilUsuarioInfoFiltrosDTO useri = usersTable.get(i);
            
            row.createCell(0).setCellValue(useri.getNickname());
            row.createCell(1).setCellValue(useri.getNombre() + " " + useri.getApellido1() + " " + useri.getApellido2());
            row.createCell(2).setCellValue(useri.getEmail());
        }

        // Ajustar automáticamente el ancho de las columnas
        for (int i = 0; i < columnas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Escribir a un ByteArrayOutputStream
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        workbook.write(bos);
        workbook.close();

        return bos.toByteArray();
    }
}
