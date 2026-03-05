package com.ptah.ptah.PDFs;

import java.io.FileOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Stream;

import com.itextpdf.text.BadElementException;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class PruebaGeneracionPDFs {
	
	public PruebaGeneracionPDFs() {
		
	}
	public void holaMundoPDF() throws Exception {
	    Document document = new Document();
	    PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream("iTextHelloWorld.pdf"));
	    
	    // Asignar el evento
	    HeaderFooterPDF event = new HeaderFooterPDF();
	    writer.setPageEvent(event);
	    
	    float leftMargin = event.getLeftMargin();
	    float rightMargin = event.getRightMargin();
	    float topMargin = event.getTopMargin();
	    float bottomMargin = event.getBottomMargin();
	    document.setMargins(leftMargin, rightMargin, topMargin + event.getHeaderHeight(), bottomMargin + event.getFooterHeight());
	    	    
	    // Abrir documento
	    document.open();

	    // Crear la tabla
	    PdfPTable table = new PdfPTable(3);
	    addTableHeader(table);
	    addRows(table);
	    table.setWidthPercentage(100);
	    table.setSplitRows(true);
	    
	    // Añadir la tabla al documento
	    document.add(table);

	    // Cerrar
	    document.close();
	}
	
	private void addTableHeader(PdfPTable table) {
	    Stream.of("column header 1", "column header 2", "column header 3")
	      .forEach(columnTitle -> {
	        PdfPCell header = new PdfPCell();
	        header.setBackgroundColor(BaseColor.LIGHT_GRAY);
	        header.setBorderWidth(2);
	        header.setPhrase(new Phrase(columnTitle));
	        table.addCell(header);
	    });
	 // Indica que la primera fila será la cabecera repetida en cada página
	    table.setHeaderRows(1);
	}
	
	private void addRows(PdfPTable table) {
		for(int i = 0; i < 600; i++) {
			//table.addCell("row "+i+", col "+i);
			PdfPCell horizontalAlignCell = new PdfPCell(new Phrase("row "+i+", col "+i));
		    horizontalAlignCell.setHorizontalAlignment(Element.ALIGN_CENTER);
		    table.addCell(horizontalAlignCell);
		}
	}
	
	private void addCustomRows(PdfPTable table) 
			  throws URISyntaxException, BadElementException, IOException {
			    Path path = Paths.get(ClassLoader.getSystemResource("images\\logoPTAH.png").toURI());
			    Image img = Image.getInstance(path.toAbsolutePath().toString());
			    img.scalePercent(10);

			    PdfPCell imageCell = new PdfPCell(img);
			    table.addCell(imageCell);

			    PdfPCell horizontalAlignCell = new PdfPCell(new Phrase("row 2, col 2"));
			    horizontalAlignCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			    table.addCell(horizontalAlignCell);

			    PdfPCell verticalAlignCell = new PdfPCell(new Phrase("row 2, col 3"));
			    verticalAlignCell.setVerticalAlignment(Element.ALIGN_BOTTOM);
			    table.addCell(verticalAlignCell);
			}
	
	private void setAbsoluteColumnWidths(PdfPTable table) throws DocumentException {
	    table.setTotalWidth(500); 
	    table.setLockedWidth(true);
	    float[] columnWidths = { 100f, 200f, 200f }; 
	    table.setWidths(columnWidths);
	}
}
