package com.ptah.ptah.Excel;

import java.io.ByteArrayOutputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Drawing;
import org.apache.poi.ss.usermodel.Picture;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.util.IOUtils;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFClientAnchor;
import org.apache.poi.xssf.usermodel.XSSFCreationHelper;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;
import com.ptah.ptah.DAO.clasesPDFRequest.BusquedaAvanzadaUsuarioPDFRequest;
import com.ptah.ptah.DAO.clasesPDFRequest.PerfilUsuarioPDFRequest;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Service.UserService;

@Component
public class PerfilUsuarioExcel {

	@Autowired
	UserService userService;
	
	public byte[] perfilUsuarioExcel(PerfilUsuarioPDFRequest perfilUsuarioPDFRequest) throws IOException, URISyntaxException {
		// Crear el libro de Excel
        XSSFWorkbook workbook = new XSSFWorkbook();
        // Crear la hoja
        XSSFSheet sheet = workbook.createSheet("Busqueda avanzada de usuarios");
        
        String nicknameUserGeneraPDF = perfilUsuarioPDFRequest.getNicknameUserGeneraPDF();
		String nicknamePerfilUsuarioParaGenerarPDF = perfilUsuarioPDFRequest.getNicknamePerfilUsuarioPDF();
		
		UserModel userGeneraPDF = this.userService.getUserModelByNickname(nicknameUserGeneraPDF);
		String tituloDocumento = "PERFIL DE USUARIO";
		String nicknameEmpleadoGeneraPDF = userGeneraPDF.getNickname() + " (" + userGeneraPDF.getNombre() + " " + userGeneraPDF.getApellidos() + ")";
		String rolEmpleadoGeneraPDF = userGeneraPDF.getRol().getName();
		String emailEmpleadoGeneraPDF = userGeneraPDF.getEmail();
		String tipoDocumentoGenerado = "Detalles del perfil del usuario " + nicknamePerfilUsuarioParaGenerarPDF;
		
		UserModel userPerfilUsuario = this.userService.getUserModelByNickname(nicknamePerfilUsuarioParaGenerarPDF);
		
        EncabezadosExcel encabezadosExcel = new EncabezadosExcel(tituloDocumento, nicknameEmpleadoGeneraPDF, rolEmpleadoGeneraPDF, emailEmpleadoGeneraPDF, tipoDocumentoGenerado);
        encabezadosExcel.setEncabezadosExcel(workbook, sheet);
        
        int filaFinalCabecera = encabezadosExcel.getFilaFinCabecera() + 1;
        
        this.agregarImagen(workbook, sheet, userPerfilUsuario.getPerfilUsuarioModel().getFoto().getFoto(), filaFinalCabecera);
        
        int filaFinalImagen = filaFinalCabecera + 11;
        
        // Crear encabezados
        escribirEncabezado(workbook, sheet, "Nickname: ", userPerfilUsuario.getNickname(), filaFinalImagen);
        escribirEncabezado(workbook, sheet, "Nombre:", userPerfilUsuario.getPerfilUsuarioModel().getNombre() + " " + userPerfilUsuario.getPerfilUsuarioModel().getApellido1() + " " + userPerfilUsuario.getPerfilUsuarioModel().getApellido2(), filaFinalImagen+1);
        escribirEncabezado(workbook, sheet, "DNI:", userPerfilUsuario.getPerfilUsuarioModel().getDni(), filaFinalImagen+2);
        escribirEncabezado(workbook, sheet, "Email:", userPerfilUsuario.getEmail(), filaFinalImagen+3);
        escribirEncabezado(workbook, sheet, "Rol:", userPerfilUsuario.getRol().getName(), filaFinalImagen+4);
        escribirEncabezado(workbook, sheet, "Domicilio:", userPerfilUsuario.getPerfilUsuarioModel().getDomicilio() + " ("+userPerfilUsuario.getPerfilUsuarioModel().getCiudadResidencia()+")", filaFinalImagen+5);
        escribirEncabezado(workbook, sheet, "Puestro de trabajo:", userPerfilUsuario.getPerfilUsuarioModel().getPuestoTrabajo(), filaFinalImagen+6);
        escribirEncabezado(workbook, sheet, "Modalidad de trabajo:", userPerfilUsuario.getPerfilUsuarioModel().getModalidadTrabajo(), filaFinalImagen+7);
        

        // Escribir a un ByteArrayOutputStream
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        workbook.write(bos);
        workbook.close();

        return bos.toByteArray();
	}
	
	public void escribirEncabezado(XSSFWorkbook workbook, XSSFSheet sheet, String nameValue, String value, int numRow) {
		Row headerRow = sheet.createRow(numRow);
        Cell cell = headerRow.createCell(0);
        cell.setCellValue(nameValue);
        XSSFCellStyle style = workbook.createCellStyle();
        XSSFFont font = workbook.createFont();
        font.setBold(true);
        style.setFont(font);
        cell.setCellStyle(style);
        headerRow.createCell(1).setCellValue(value);
	}
	
	public void agregarImagen(XSSFWorkbook workbook, XSSFSheet sheet, byte[] bytes, int fila) throws IOException {
	    if (bytes == null || bytes.length == 0) {
	        // Si no hay bytes de la imagen, escribir el texto en la celda
	        Row row = sheet.createRow(fila);
	        row.createCell(0).setCellValue("<sin foto de perfil>");
	        return;
	    }

	    // Detectar formato de la imagen
	    int pictureType = detectPictureType(bytes);
	    if (pictureType == -1) {
	        // Si no se detecta, puedes elegir un valor por defecto o lanzar excepción
	        throw new IOException("Formato de imagen no soportado");
	    }

	    // Agregar la imagen al libro
	    int pictureIdx = workbook.addPicture(bytes, pictureType);

	    // Crear un dibujo en la hoja
	    XSSFCreationHelper helper = workbook.getCreationHelper();
	    Drawing<?> drawing = sheet.createDrawingPatriarch();

	    // Crear un anchor para definir la posición y tamaño de la imagen
	    XSSFClientAnchor anchor = helper.createClientAnchor();

	    // Define la posición (columna 0 a 5, fila 'fila' a 'fila+5')
	    anchor.setCol1(0);
	    anchor.setCol2(5);
	    anchor.setRow1(fila);
	    anchor.setRow2(fila + 10);

	    // Crear la imagen en el dibujo
	    Picture pict = drawing.createPicture(anchor, pictureIdx);
	    // Ajustar la imagen para que ocupe exactamente esas celdas
	 // Define el tamaño deseado en píxeles
	    int anchoDeseadoPixeles = 1; // 5 columnas
	    int alturaDeseadaPixeles = 1; // 5 filas

	    // Opcional: si conoces las dimensiones originales de la imagen, calcula la escala
	    // Aquí asumimos que quieres ajustar la imagen para que ocupe exactamente esas celdas
	    double escalaX = (double)anchoDeseadoPixeles; //* ancho original de la imagen en píxeles */;
	    double escalaY = (double)alturaDeseadaPixeles; //* alto original de la imagen en píxeles */;

	    // Usa la escala menor para mantener la proporción
	    double escala = Math.min(escalaX, escalaY);

	    // Luego
	    pict.resize(escala);
	}

	// Función para detectar el tipo de imagen basado en los bytes
	private int detectPictureType(byte[] imageBytes) {
	    if (imageBytes == null || imageBytes.length < 4) {
	        return -1;
	    }
	    // Verificar magic numbers comunes
	    if (imageBytes[0] == (byte)0x89 && imageBytes[1] == 0x50 && imageBytes[2] == 0x4E && imageBytes[3] == 0x47) {
	        return XSSFWorkbook.PICTURE_TYPE_PNG; // PNG
	    } else if (imageBytes[0] == (byte)0xFF && imageBytes[1] == (byte)0xD8) {
	        return XSSFWorkbook.PICTURE_TYPE_JPEG; // JPEG
	    } else if (imageBytes[0] == (byte)0x47 && imageBytes[1] == 0x49 && imageBytes[2] == 0x46) {
	        return XSSFWorkbook.PICTURE_TYPE_GIF; // GIF (si soportas GIF)
	    }
	    // Añadir más detecciones si es necesario
	    return -1; // No reconocido
	}
}
