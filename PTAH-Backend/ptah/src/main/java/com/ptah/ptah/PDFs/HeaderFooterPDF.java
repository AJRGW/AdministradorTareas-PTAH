package com.ptah.ptah.PDFs;

import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.nio.file.Path;
import java.nio.file.Paths;

import com.itextpdf.text.BadElementException;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Image;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfContentByte;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfPageEventHelper;
import com.itextpdf.text.pdf.PdfWriter;

public class HeaderFooterPDF extends PdfPageEventHelper {
	private final float HEADER_HEIGHT = 120f;
	private final float FOOTER_HEIGHT = 50f;
	private final float leftMargin = 36f;
	private final float bottomMargin = 36f;
	private final float rightMargin = 36f;
	private final float topMargin = 36f;
	
	private String titulo;
	private String nicknameEmpleado;
	private String rolEmpleado;
	private String emailEmpleado;
	private String tipoDocumento;
	
	public HeaderFooterPDF() {
		this.titulo = "No Especificado";
		this.nicknameEmpleado = "No Especificado";
		this.rolEmpleado = "No Especificado";
		this.emailEmpleado = "No Especificado";
		this.tipoDocumento = "No Especificado";
	}
    public HeaderFooterPDF(String titulo, String nicknameEmpleado, String rolEmpleado, String emailEmpleado, String tipoDocumento) {
    	this.titulo = titulo;
    	this.nicknameEmpleado = nicknameEmpleado;
    	this.rolEmpleado = rolEmpleado;
    	this.emailEmpleado = emailEmpleado;
    	this.tipoDocumento = tipoDocumento;
    }

    public final float getLeftMargin() {
    	return this.leftMargin;
    }
    public final float getBottomMargin() {
    	return this.bottomMargin;
    }
    public final float getRightMargin() {
    	return this.rightMargin;
    }
    public final float getTopMargin() {
    	return this.topMargin;
    }
    public final float getHeaderHeight() {
    	return this.HEADER_HEIGHT;
    }
    
    public final float getFooterHeight() {
    	return this.FOOTER_HEIGHT;
    }
    
    @Override
    public void onEndPage(PdfWriter writer, Document document) {
        PdfContentByte cb = writer.getDirectContent();

        // Crear la sección 1 en cada página
        crearSection1(cb, document);

        // Crear la seccion 3 en cada pagina
        try {
			crearSection3(cb, document);
		} catch (BadElementException | URISyntaxException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        
    }
    
    private void crearSection1(PdfContentByte cb, Document document) {
    	// Obtener dimensiones de la página
        float pageWidth = document.getPageSize().getWidth();
        float yPosition = document.getPageSize().getTop() - 40; // ajusta en Y si es necesario

        // Dibujar el rectángulo negro en la parte superior
	     cb.saveState();
	     cb.setColorFill(BaseColor.BLACK);
	     // La posición del rectángulo: desde el margen izquierdo hasta el derecho, en la parte superior
	     float padding = 10f; // ajusta según preferencia
	     float rectLeft = document.leftMargin();
	     float rectRight = pageWidth - document.rightMargin();
	     float rectWidth = rectRight - rectLeft;
	     float rectHeight = 40f; // altura del fondo, ajusta si quieres más espacio
	     cb.rectangle(rectLeft, yPosition - 10, rectWidth, rectHeight);
	     cb.fill();
	     cb.restoreState();

        Font fontTitle = FontFactory.getFont(FontFactory.TIMES_BOLD, 16, BaseColor.WHITE);
        Phrase tituloDocumento = new Phrase();
        Chunk chunkTitle = new Chunk("  " + this.titulo + "  ", fontTitle);
        chunkTitle.setBackground(BaseColor.BLACK);
        tituloDocumento.add(chunkTitle);

        // Dibujar el título centrado
        ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, tituloDocumento, pageWidth / 2, yPosition, 0);

        
        // Fuente para el resto de la cabecera:
        Font fontSecion = FontFactory.getFont(FontFactory.TIMES, 12, BaseColor.BLACK);
        Font fontSecionBold  = FontFactory.getFont(FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
        
        Phrase empleadoGeneraDocumento = new Phrase();
        Chunk emplNick = new Chunk("Empleado que ha sacado el listado: ", fontSecionBold);
        Chunk emplNickRell = new Chunk(this.nicknameEmpleado, fontSecion);
        empleadoGeneraDocumento.add(emplNick);
        empleadoGeneraDocumento.add(emplNickRell);
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, empleadoGeneraDocumento, document.leftMargin(), document.getPageSize().getTop() - 70, 0);
    
        Phrase rolEmpleadoGeneraDocumento = new Phrase();
        Chunk rolEmplNick = new Chunk("Rol de "+this.nicknameEmpleado+": ", fontSecionBold);
        Chunk rolEmplNickRell = new Chunk(this.rolEmpleado, fontSecion);
        rolEmpleadoGeneraDocumento.add(rolEmplNick);
        rolEmpleadoGeneraDocumento.add(rolEmplNickRell);
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, rolEmpleadoGeneraDocumento, document.leftMargin(), document.getPageSize().getTop() - 85, 0);
    
        Phrase emailEmpleadoGeneraDocumento = new Phrase();
        Chunk emailEmplNick = new Chunk("Email de "+this.nicknameEmpleado+": ", fontSecionBold);
        Chunk emailEmplNickRell = new Chunk(this.emailEmpleado, fontSecion);
        emailEmpleadoGeneraDocumento.add(emailEmplNick);
        emailEmpleadoGeneraDocumento.add(emailEmplNickRell);
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, emailEmpleadoGeneraDocumento, document.leftMargin(), document.getPageSize().getTop() - 100, 0);
    
        String antesDe = "";
        String filtros = "";
        if(this.tipoDocumento.contains("filtros:")) {
        	String[] split = this.tipoDocumento.split("filtros\\:");
        	antesDe += split[0] + " filtros: ";
        	filtros += "    -> " + split[1];
            Phrase tipoDocumentoGeneraDocumento = new Phrase();
	        Chunk tipoDocNick = new Chunk("Tipo de documento: ", fontSecionBold);
	        Chunk tipoDocNickRell = new Chunk(antesDe, fontSecion);
	        tipoDocumentoGeneraDocumento.add(tipoDocNick);
	        tipoDocumentoGeneraDocumento.add(tipoDocNickRell);
	        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, tipoDocumentoGeneraDocumento, document.leftMargin(), document.getPageSize().getTop() - 115, 0);
	        
	        Phrase filtrosGeneraDocumento = new Phrase();
	        Chunk filtrosGenDoc = new Chunk(filtros, fontSecion);
	        filtrosGeneraDocumento.add(filtrosGenDoc);
	        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, filtrosGeneraDocumento, document.leftMargin(), document.getPageSize().getTop() - 130, 0);
	        
        }else {
	        Phrase tipoDocumentoGeneraDocumento = new Phrase();
	        Chunk tipoDocNick = new Chunk("Tipo de documento: ", fontSecionBold);
	        Chunk tipoDocNickRell = new Chunk(this.tipoDocumento, fontSecion);
	        tipoDocumentoGeneraDocumento.add(tipoDocNick);
	        tipoDocumentoGeneraDocumento.add(tipoDocNickRell);
	        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, tipoDocumentoGeneraDocumento, document.leftMargin(), document.getPageSize().getTop() - 115, 0);
        }
        
        Phrase separador = new Phrase();
        String separ = "----------------------------------------------------------------------------------------------------------------------------------";
        Chunk separadorChunk = new Chunk(separ, fontSecion);
        separador.add(separadorChunk);
        ColumnText.showTextAligned(cb, Element.ALIGN_CENTER, separador, pageWidth / 2, document.getPageSize().getTop() - 150, 0);
    }
    
    private void crearSection3(PdfContentByte cb, Document document) throws URISyntaxException, MalformedURLException, IOException, DocumentException {
        // Obtener dimensiones de la página
        float pageWidth = document.getPageSize().getWidth();
        float pageHeight = document.getPageSize().getHeight();

        // Cargar la imagen
        Path path = Paths.get(ClassLoader.getSystemResource("images/firmaDocumentosPTAH.jpg").toURI());
        Image img = Image.getInstance(path.toAbsolutePath().toString());

        // Opcional: ajustar tamaño de la imagen si es necesario
        img.scaleToFit(150, 50); // por ejemplo, ajusta tamaño si es necesario

        // Posición centrada en la página
        float imageX = (pageWidth - img.getScaledWidth()) / 2;
        float imageY = document.bottomMargin() - 50; // ajusta en Y si es necesario

        // Establece la posición de la imagen
        img.setAbsolutePosition(imageX, imageY);

        // Agrega la imagen al contenido
        cb.addImage(img);
    }
    
    /**
    @Override
    public void onEndPage(PdfWriter writer, Document document) {
        PdfContentByte cb = writer.getDirectContent();

        // Dibuja sección 1 (encabezado) en la parte superior
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, section1Content,
                document.leftMargin(), document.getPageSize().getTop() - 30, 0);

        // Dibuja sección 3 (firma) en la parte inferior
        ColumnText.showTextAligned(cb, Element.ALIGN_LEFT, section3Content,
                document.leftMargin(), document.bottomMargin(), 0);
    }
    */
}