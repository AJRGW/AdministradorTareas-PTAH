package com.ptah.ptah.PDFs;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.MalformedURLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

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
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;
import com.ptah.ptah.DAO.clasesPDFRequest.BusquedaAvanzadaUsuarioPDFRequest;
import com.ptah.ptah.DAO.clasesPDFRequest.PerfilUsuarioPDFRequest;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Service.UserService;

@Component
public class PerfilUsuarioPDF {
	
	@Autowired
	UserService userService;
	
	public byte[] perfilUsuarioPDF(PerfilUsuarioPDFRequest perfilUsuarioPDFRequest) throws DocumentException, MalformedURLException, IOException {
		String nicknameUserGeneraPDF = perfilUsuarioPDFRequest.getNicknameUserGeneraPDF();
		String nicknamePerfilUsuarioParaGenerarPDF = perfilUsuarioPDFRequest.getNicknamePerfilUsuarioPDF();
		
		UserModel userGeneraPDF = this.userService.getUserModelByNickname(nicknameUserGeneraPDF);
		String tituloDocumento = "PERFIL DE USUARIO";
		String nicknameEmpleadoGeneraPDF = userGeneraPDF.getNickname() + " (" + userGeneraPDF.getNombre() + " " + userGeneraPDF.getApellidos() + ")";
		String rolEmpleadoGeneraPDF = userGeneraPDF.getRol().getName();
		String emailEmpleadoGeneraPDF = userGeneraPDF.getEmail();
		String tipoDocumentoGenerado = "Detalles del perfil del usuario " + nicknamePerfilUsuarioParaGenerarPDF;
		
		UserModel userPerfilUsuario = this.userService.getUserModelByNickname(nicknamePerfilUsuarioParaGenerarPDF);
		
		//LUEGO LA GENERACION DEL PDF
		Document document = new Document();
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		PdfWriter writer = PdfWriter.getInstance(document, baos);
		
	    // Asignar el evento
	    HeaderFooterPDF event = new HeaderFooterPDF(tituloDocumento, nicknameEmpleadoGeneraPDF, rolEmpleadoGeneraPDF, emailEmpleadoGeneraPDF, tipoDocumentoGenerado);
	    writer.setPageEvent(event);
	    
	    float leftMargin = event.getLeftMargin();
	    float rightMargin = event.getRightMargin();
	    float topMargin = event.getTopMargin();
	    float bottomMargin = event.getBottomMargin();
	    document.setMargins(leftMargin, rightMargin, topMargin + event.getHeaderHeight(), bottomMargin + event.getFooterHeight());
	    	    
	    // Abrir documento
	    document.open();

	    // Añadir la foto del usuario
	    if(userPerfilUsuario.getPerfilUsuarioModel().getFoto().getFoto() != null && userPerfilUsuario.getPerfilUsuarioModel().getFoto().getFoto().length > 0) {
	        Image fotoUsuario = com.itextpdf.text.Image.getInstance(userPerfilUsuario.getPerfilUsuarioModel().getFoto().getFoto());
	        fotoUsuario.scaleToFit(150, 150);
	        fotoUsuario.setAlignment(Element.ALIGN_CENTER);
	        fotoUsuario.setSpacingAfter(20);
	        document.add(fotoUsuario);
	    }else {
		    Font labelFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
		    Font valueFont = FontFactory.getFont(FontFactory.TIMES, 12, BaseColor.BLACK);
	    	Paragraph p = new Paragraph();
		    p.add(new Chunk("<Sin foto de perfil>", valueFont));
		    p.setSpacingAfter(10);
		    p.setAlignment(Element.ALIGN_CENTER);
		    document.add(p);	
	    }

	    // Añadir detalles del perfil
	    Font labelFont = FontFactory.getFont(FontFactory.TIMES_BOLD, 12, BaseColor.BLACK);
	    Font valueFont = FontFactory.getFont(FontFactory.TIMES, 12, BaseColor.BLACK);

	    // Helper para agregar línea de texto
	    addProfileLine(document, "Nickname:", userPerfilUsuario.getNickname(), labelFont, valueFont);
	    addProfileLine(document, "Nombre:", userPerfilUsuario.getPerfilUsuarioModel().getNombre() + " " + userPerfilUsuario.getPerfilUsuarioModel().getApellido1() + " " + userPerfilUsuario.getPerfilUsuarioModel().getApellido2(), labelFont, valueFont);
	    addProfileLine(document, "DNI:", userPerfilUsuario.getPerfilUsuarioModel().getDni(), labelFont, valueFont);
	    addProfileLine(document, "Email:", userPerfilUsuario.getEmail(), labelFont, valueFont);
	    addProfileLine(document, "Rol:", userPerfilUsuario.getRol().getName(), labelFont, valueFont);
	    addProfileLine(document, "Domicilio:", userPerfilUsuario.getPerfilUsuarioModel().getDomicilio() + " ("+userPerfilUsuario.getPerfilUsuarioModel().getCiudadResidencia()+")", labelFont, valueFont);
	    addProfileLine(document, "Puestro de trabajo:", userPerfilUsuario.getPerfilUsuarioModel().getPuestoTrabajo(), labelFont, valueFont);
	    addProfileLine(document, "Modalidad de trabajo:", userPerfilUsuario.getPerfilUsuarioModel().getModalidadTrabajo(), labelFont, valueFont);

	    // Cerrar
	    document.close();
	    return baos.toByteArray();
	}
	
	private void addProfileLine(Document document, String label, String value, Font labelFont, Font valueFont) throws DocumentException {
	    Paragraph p = new Paragraph();
	    p.add(new Chunk(label + " ", labelFont));
	    p.add(new Chunk(value != null ? value : "N/A", valueFont));
	    p.setSpacingAfter(10);
	    document.add(p);
	}
}
