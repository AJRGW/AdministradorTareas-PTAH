package com.ptah.ptah.Excel;

import java.io.FileInputStream;
import java.io.IOException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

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

public class EncabezadosExcel {
	private final int filaResto = 5;
	
	private String titulo;
	private String nicknameEmpleado;
	private String rolEmpleado;
	private String emailEmpleado;
	private String tipoDocumento;
	
	public EncabezadosExcel() {
		this.titulo = "No Especificado";
		this.nicknameEmpleado = "No Especificado";
		this.rolEmpleado = "No Especificado";
		this.emailEmpleado = "No Especificado";
		this.tipoDocumento = "No Especificado";
	}
    public EncabezadosExcel(String titulo, String nicknameEmpleado, String rolEmpleado, String emailEmpleado, String tipoDocumento) {
    	this.titulo = titulo;
    	this.nicknameEmpleado = nicknameEmpleado;
    	this.rolEmpleado = rolEmpleado;
    	this.emailEmpleado = emailEmpleado;
    	this.tipoDocumento = tipoDocumento;
    }
	
	public final int getFilaFinCabecera() {
		return this.filaResto;
	}
	
	public void setEncabezadosExcel(XSSFWorkbook workbook, XSSFSheet sheet) throws URISyntaxException, IOException {
		// Crear estilo para el título principal
        XSSFCellStyle styleTitle = workbook.createCellStyle();
        XSSFFont fontTitle = workbook.createFont();
        fontTitle.setBold(true);
        fontTitle.setFontHeightInPoints((short) 14); // Puedes ajustar el tamaño si quieres
        styleTitle.setFont(fontTitle);
        styleTitle.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.CENTER);
        // Crear fila para el título principal (Fila 0)
        Row titleRow = sheet.createRow(0);
        Cell cellTitle = titleRow.createCell(0);
        cellTitle.setCellValue(this.titulo);
        cellTitle.setCellStyle(styleTitle);
        // Combinar varias celdas en la fila 0 para que el título abarque varias columnas
        int totalColumns = 4; // Número de columnas en la tabla
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                0, // fila de inicio
                0, // fila de fin
                0, // columna de inicio
                10 // columna de fin
        ));
        
        
        // Crear estilo para el empleado que genera el documento
        XSSFCellStyle styleEmpl = workbook.createCellStyle();
        XSSFFont fontEmpl = workbook.createFont();
        fontEmpl.setBold(true);
        fontEmpl.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleEmpl.setFont(fontEmpl);
        styleEmpl.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        // Crear fila para el título principal (Fila 0)
        Row emplRow = sheet.createRow(1);
        Cell cellEmpl = emplRow.createCell(0);
        cellEmpl.setCellValue("Empleado que ha sacado el listado: ");
        cellEmpl.setCellStyle(styleEmpl);
        // Combinar varias celdas en la fila 0 para que el título abarque varias columnas
        //int totalColumns = 4; // Número de columnas en la tabla
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                1, // fila de inicio
                1, // fila de fin
                0, // columna de inicio
                5 // columna de fin
        ));
        XSSFCellStyle styleEmplParam = workbook.createCellStyle();
        XSSFFont fontEmplParam = workbook.createFont();
        fontEmplParam.setBold(false);
        fontEmplParam.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleEmplParam.setFont(fontEmplParam);
        styleEmplParam.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        Cell cellEmplParametro = emplRow.createCell(6);
        cellEmplParametro.setCellValue(this.nicknameEmpleado);
        cellEmplParametro.setCellStyle(styleEmplParam);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                1, // fila de inicio
                1, // fila de fin
                6, // columna de inicio
                10 // columna de fin
        ));
        
        // Crear estilo para el rol del empleado que genera el documento
        XSSFCellStyle styleRolEmpl = workbook.createCellStyle();
        XSSFFont fontRolEmpl = workbook.createFont();
        fontRolEmpl.setBold(true);
        fontRolEmpl.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleRolEmpl.setFont(fontRolEmpl);
        styleRolEmpl.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        // Crear fila para el título principal (Fila 0)
        Row rolEmplRow = sheet.createRow(2);
        Cell cellRolEmpl = rolEmplRow.createCell(0);
        cellRolEmpl.setCellValue("Rol de "+this.nicknameEmpleado+": ");
        cellRolEmpl.setCellStyle(styleRolEmpl);
        // Combinar varias celdas en la fila 0 para que el título abarque varias columnas
        //int totalColumns = 4; // Número de columnas en la tabla
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                2, // fila de inicio
                2, // fila de fin
                0, // columna de inicio
                5 // columna de fin
        ));
        XSSFCellStyle styleRolEmplParam = workbook.createCellStyle();
        XSSFFont fontRolEmplParam = workbook.createFont();
        fontRolEmplParam.setBold(false);
        fontRolEmplParam.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleRolEmplParam.setFont(fontRolEmplParam);
        styleRolEmplParam.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        Cell cellRolEmplParametro = rolEmplRow.createCell(6);
        cellRolEmplParametro.setCellValue(this.rolEmpleado);
        cellRolEmplParametro.setCellStyle(styleRolEmplParam);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                2, // fila de inicio
                2, // fila de fin
                6, // columna de inicio
                10 // columna de fin
        ));
        
        // Crear estilo para el email del empleado que genera el documento
        XSSFCellStyle styleEmailEmpl = workbook.createCellStyle();
        XSSFFont fontEmailEmpl = workbook.createFont();
        fontEmailEmpl.setBold(true);
        fontEmailEmpl.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleEmailEmpl.setFont(fontEmailEmpl);
        styleEmailEmpl.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        // Crear fila para el título principal (Fila 0)
        Row emailEmplRow = sheet.createRow(3);
        Cell cellEmailEmpl = emailEmplRow.createCell(0);
        cellEmailEmpl.setCellValue("Email de "+this.nicknameEmpleado+": ");
        cellEmailEmpl.setCellStyle(styleEmailEmpl);
        // Combinar varias celdas en la fila 0 para que el título abarque varias columnas
        //int totalColumns = 4; // Número de columnas en la tabla
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                3, // fila de inicio
                3, // fila de fin
                0, // columna de inicio
                5 // columna de fin
        ));
        XSSFCellStyle styleEmailEmplParam = workbook.createCellStyle();
        XSSFFont fontEmailEmplParam = workbook.createFont();
        fontEmailEmplParam.setBold(false);
        fontEmailEmplParam.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleEmailEmplParam.setFont(fontEmailEmplParam);
        styleEmailEmplParam.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        Cell cellEmailEmplParametro = emailEmplRow.createCell(6);
        cellEmailEmplParametro.setCellValue(this.emailEmpleado);
        cellEmailEmplParametro.setCellStyle(styleRolEmplParam);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                3, // fila de inicio
                3, // fila de fin
                6, // columna de inicio
                10 // columna de fin
        ));
        
        // Crear estilo para el tipo de documento del documento
        XSSFCellStyle styleTipoDoc = workbook.createCellStyle();
        XSSFFont fontTipoDoc = workbook.createFont();
        fontTipoDoc.setBold(true);
        fontTipoDoc.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleTipoDoc.setFont(fontTipoDoc);
        styleTipoDoc.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        // Crear fila para el título principal (Fila 0)
        Row tipoDocRow = sheet.createRow(4);
        Cell cellTipoDoc = tipoDocRow.createCell(0);
        cellTipoDoc.setCellValue("Tipo de documento: ");
        cellTipoDoc.setCellStyle(styleEmailEmpl);
        // Combinar varias celdas en la fila 0 para que el título abarque varias columnas
        //int totalColumns = 4; // Número de columnas en la tabla
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                4, // fila de inicio
                4, // fila de fin
                0, // columna de inicio
                5 // columna de fin
        ));
        XSSFCellStyle styleTipoDocParam = workbook.createCellStyle();
        XSSFFont fontTipoDocParam = workbook.createFont();
        fontTipoDocParam.setBold(false);
        fontTipoDocParam.setFontHeightInPoints((short) 12); // Puedes ajustar el tamaño si quieres
        styleTipoDocParam.setFont(fontTipoDocParam);
        styleTipoDocParam.setAlignment(org.apache.poi.ss.usermodel.HorizontalAlignment.LEFT);
        Cell cellTipoDocParametro = tipoDocRow.createCell(6);
        cellTipoDocParametro.setCellValue(this.tipoDocumento);
        cellTipoDocParametro.setCellStyle(styleRolEmplParam);
        sheet.addMergedRegion(new org.apache.poi.ss.util.CellRangeAddress(
                4, // fila de inicio
                4, // fila de fin
                6, // columna de inicio
                10 // columna de fin
        ));
        Path path = Paths.get(ClassLoader.getSystemResource("images/firmaDocumentosPTAH.jpg").toURI());
        String rutaImagen = path.toAbsolutePath().toString();
        this.agregarImagen(workbook, sheet, rutaImagen);
	}
	
	// Método para agregar la imagen
	public void agregarImagen(XSSFWorkbook workbook, XSSFSheet sheet, String rutaImagen) throws IOException {
	    // Leer la imagen en un array de bytes
	    FileInputStream inputStream = new FileInputStream(rutaImagen);
	    byte[] bytes = IOUtils.toByteArray(inputStream);
	    inputStream.close();

	    // Agregar la imagen al libro
	    int pictureIdx = workbook.addPicture(bytes, XSSFWorkbook.PICTURE_TYPE_PNG); // o JPG, dependiendo del formato

	    // Crear un dibujo en la hoja
	    XSSFCreationHelper helper = workbook.getCreationHelper();
	    Drawing<?> drawing = sheet.createDrawingPatriarch();

	    // Crear un anchor para definir la posición y tamaño de la imagen
	    XSSFClientAnchor anchor = helper.createClientAnchor();

	    // Definir posición: desde columna 10 (K) hasta columna 20 (T)
	    anchor.setCol1(11);
	    anchor.setCol2(30);
	    // Desde fila 1 hasta fila 5 (recuerda que en POI las filas comienzan en 0)
	    anchor.setRow1(0);
	    anchor.setRow2(5);

	    // Opcional: Escalar la imagen si quieres ajustarla a esas celdas
	    // Puedes hacerlo ajustando el tamaño de la imagen con la función resize
	    // por ejemplo, si quieres que ocupe exactamente esas celdas:
	    Picture pict = drawing.createPicture(anchor, pictureIdx);
	    pict.resize(); // Esto ajusta la imagen al tamaño del anchor definido
	}
}
