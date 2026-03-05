package com.ptah.ptah.Excel;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.URISyntaxException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class PruebaGeneracionExcel {

    public void holaMundoExcel() throws IOException, URISyntaxException {
        // Crear el libro de Excel
        XSSFWorkbook workbook = new XSSFWorkbook();
        // Crear la hoja
        XSSFSheet sheet = workbook.createSheet("Prueba de generacion de excel");
        
        EncabezadosExcel encabezadosExcel = new EncabezadosExcel();
        encabezadosExcel.setEncabezadosExcel(workbook, sheet);
        
        int filaFinalCabecera = encabezadosExcel.getFilaFinCabecera();
        
        // Crear encabezados
        Row headerRow = sheet.createRow(filaFinalCabecera + 1);
        String[] columnas = {"ID", "Nombre", "Precio", "Cantidad"};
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
        for (int i = 0; i < 600; i++) {
            Row row = sheet.createRow(rowNum++);

            row.createCell(0).setCellValue("id" + i);
            row.createCell(1).setCellValue("nombre" + i);
            row.createCell(2).setCellValue("precio" + i);
            row.createCell(3).setCellValue("cantidad" + i);
        }

        // Ajustar automáticamente el ancho de las columnas
        for (int i = 0; i < columnas.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Escribir el archivo en disco
        try (FileOutputStream fileOut = new FileOutputStream("holamundo.xlsx")) {
            workbook.write(fileOut);
        }
        workbook.close();
    }
}