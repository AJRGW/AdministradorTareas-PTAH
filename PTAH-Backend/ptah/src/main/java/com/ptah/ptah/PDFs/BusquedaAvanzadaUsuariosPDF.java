package com.ptah.ptah.PDFs;

import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.util.List;
import java.util.stream.Stream;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import com.ptah.ptah.DAO.clasesBusquedaAvanzada.BusquedaAvanzadaUsuariosDAO;
import com.ptah.ptah.DAO.clasesPDFRequest.BusquedaAvanzadaUsuarioPDFRequest;
import com.ptah.ptah.DAO.clasesPaginacion.paginacionRequest.PaginacionUsuariosRequest;
import com.ptah.ptah.DTO.Filtros.UsuarioYperfilUsuarioInfoFiltrosDTO;
import com.ptah.ptah.Model.UserModel;
import com.ptah.ptah.Repository.RolRepository;
import com.ptah.ptah.Service.RolService;
import com.ptah.ptah.Service.UserService;

@Component
public class BusquedaAvanzadaUsuariosPDF {
	@Autowired
	UserService userService;
	
	@Autowired
	RolRepository rolService;
	
	public byte[] busquedaAvanzadaUsuariosPDF(BusquedaAvanzadaUsuarioPDFRequest busquedaAvanzadaUsuarioPDFRequest) throws DocumentException {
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

	    // Crear la tabla
	    PdfPTable table = new PdfPTable(3);
	    addTableHeader(table);
	    for(int i = 0; i < usersTable.size(); i++) {
			//table.addCell("row "+i+", col "+i);
	    	UsuarioYperfilUsuarioInfoFiltrosDTO useri = usersTable.get(i);
	    	String nicknameUseri = useri.getNickname();
	    	String nombreUseri = useri.getNombre() + " " + useri.getApellido1() + " " + useri.getApellido2();
	    	String emailUseri = useri.getEmail();
	    	
	    	Font fonti = FontFactory.getFont(FontFactory.TIMES, 10, BaseColor.BLACK);
	        
	    	Phrase phraseiNicknameUseri = new Phrase();
	        Chunk chunkiNicknameUseri = new Chunk(nicknameUseri, fonti);
	        phraseiNicknameUseri.add(chunkiNicknameUseri);
			PdfPCell horizontalAlignCellNickname = new PdfPCell(phraseiNicknameUseri);
			horizontalAlignCellNickname.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(horizontalAlignCellNickname);
		    
		    Phrase phraseiNombreUseri = new Phrase();
	        Chunk chunkiNombreUseri = new Chunk(nombreUseri, fonti);
	        phraseiNombreUseri.add(chunkiNombreUseri);
		    PdfPCell horizontalAlignCellNombre = new PdfPCell(new Phrase(phraseiNombreUseri));
		    horizontalAlignCellNombre.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(horizontalAlignCellNombre);
		    
		    Phrase phraseiEmailUseri = new Phrase();
	        Chunk chunkiEmailUseri = new Chunk(emailUseri, fonti);
	        phraseiEmailUseri.add(chunkiEmailUseri);
		    PdfPCell horizontalAlignCellEmail = new PdfPCell(new Phrase(phraseiEmailUseri));
		    horizontalAlignCellEmail.setHorizontalAlignment(Element.ALIGN_LEFT);
		    table.addCell(horizontalAlignCellEmail);
		    
		}
	    table.setWidthPercentage(100);
	    table.setSplitRows(true);
	    
	    // Añadir la tabla al documento
	    document.add(table);

	    // Cerrar
	    document.close();
	    return baos.toByteArray();
	}
	
	private void addTableHeader(PdfPTable table) {
	    Stream.of("Nickname", "Nombre", "Email")
	      .forEach(columnTitle -> {
	        PdfPCell header = new PdfPCell();
	        header.setBackgroundColor(BaseColor.BLACK);
	        header.setBorderWidth(2);
	        header.setBorderColor(BaseColor.WHITE);
	        Phrase phrasei = new Phrase();
	        Font fonti = FontFactory.getFont(FontFactory.TIMES_BOLD, 12, BaseColor.WHITE);
	        Chunk chunki = new Chunk(columnTitle, fonti);
	        phrasei.add(chunki);
	        header.setPhrase(phrasei);
	        table.addCell(header);
	    });
	 // Indica que la primera fila será la cabecera repetida en cada página
	    table.setHeaderRows(1);
	}
	
}
