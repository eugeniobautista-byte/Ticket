package mx.edu.cecyteo.soporte.business.ticketPdf;

import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.property.TextAlignment;
import com.itextpdf.layout.property.UnitValue;
import com.itextpdf.layout.property.VerticalAlignment;
import mx.edu.cecyteo.soporte.business.PdfFunctions;
import mx.edu.cecyteo.soporte.business.itexthelpers.RoundBorderCell;
import mx.edu.cecyteo.soporte.model.ticket.Ticket;
import mx.edu.cecyteo.soporte.shared.AppFuntions;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;

public class TicketPdf {
    private static Cell crearCell() {
        return new Cell().setPadding(5f);
    }

    private static Paragraph crearParagraph() {
        return new Paragraph().setTextAlignment(TextAlignment.CENTER).setVerticalAlignment(VerticalAlignment.MIDDLE);
    }
    public static byte[] generatePdf(TicketResources resources, Ticket ticket) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfDocument pdfDoc = new PdfDocument(new PdfWriter(baos));
        Document document = new Document(pdfDoc, PageSize.LETTER);
        //document.setMargins(PdfFunctions.cmToPoints(1f), PdfFunctions.cmToPoints(1f), PdfFunctions.cmToPoints(1f), PdfFunctions.cmToPoints(1f));
        document.add(new Paragraph().add(resources.getLogoCecyte()));


        document.add(PdfFunctions.createParagraph().setTextAlignment(TextAlignment.CENTER).add(
                PdfFunctions.createText("Colegio de Estudios Cientificos y Tecnologicos del Estado de Oaxaca", 12 )).setFont(resources.getMonserratBold())
        );
        document.add(PdfFunctions.createParagraph().setTextAlignment(TextAlignment.CENTER).add(
                PdfFunctions.createText("Departamento de Sistemas, Redes y Soporte Técnico", 11 )).setFont(resources.getMonserratBold())
        );

        document.add(new Paragraph("\n"));
        String dateTicket= AppFuntions.formatToDate(ticket.getDateStart());
        Paragraph headerTicketContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Ticket: # "+ticket.getFolio(), 12 )).setFont(resources.getMonserratBold());
        Paragraph headerServContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Servicio: "+ticket.getServiceType().getName(), 11 )).setFont(resources.getMonserrat());
        Paragraph headerDateContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Fecha: "+dateTicket, 11 )).setFont(resources.getMonserrat());

        Cell headerCctCell = PdfFunctions.createCell().add(headerTicketContainer).setPaddingTop(PdfFunctions.cmToPoints(0.06f)).setPaddingBottom(PdfFunctions.cmToPoints(0.1f));
        Cell headerUacTypeCell = PdfFunctions.createCell().add(headerDateContainer).setPaddingTop(PdfFunctions.cmToPoints(0.06f)).setPaddingBottom(PdfFunctions.cmToPoints(0.1f));
        Cell headerEmptyCell = PdfFunctions.createCell().add(headerServContainer).setPaddingTop(PdfFunctions.cmToPoints(0.06f)).setPaddingBottom(PdfFunctions.cmToPoints(0.1f));;
        Table headersTable = new Table(new float[]{PdfFunctions.cmToPoints(10f),PdfFunctions.cmToPoints(10f),PdfFunctions.cmToPoints(10f)})
                .useAllAvailableWidth()
                .addCell(headerCctCell)
                .addCell(headerEmptyCell)
                .addCell(headerUacTypeCell);

        Paragraph userContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Usuario:", 10 )).setFont(resources.getMonserrat());
        Paragraph areaContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Area:", 10 )).setFont(resources.getMonserrat());
        Paragraph telefonoContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Telefono:", 10 )).setFont(resources.getMonserrat());
        Paragraph emailContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Correo:", 10 )).setFont(resources.getMonserrat());

        Paragraph userDContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText(ticket.getUser().getFullname(), 10 )).setFont(resources.getMonserrat());
        Paragraph areaDContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Almacen", 10 )).setFont(resources.getMonserrat());
        Paragraph telefonoDContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("020923", 10 )).setFont(resources.getMonserrat());
        Paragraph emailDContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText(ticket.getUser().getEmail(), 10 )).setFont(resources.getMonserrat());


        Cell userCell = PdfFunctions.createCell().add(userContainer);
        Cell areaCell = PdfFunctions.createCell().add(areaContainer);
        Cell telCell = PdfFunctions.createCell().add(telefonoContainer);
        Cell emailCell = PdfFunctions.createCell().add(emailContainer);

        Cell userCell2 = PdfFunctions.createCell().add(userDContainer);
        Cell areaCell2 = PdfFunctions.createCell().add(areaDContainer);
        Cell telCell2 = PdfFunctions.createCell().add(telefonoDContainer);
        Cell emailCell2 = PdfFunctions.createCell().add(emailDContainer);

        Table userTable = new Table(UnitValue.createPercentArray(new float[]{25, 25, 25,25}))
                .useAllAvailableWidth()
                .addCell(userCell)
                .addCell(areaCell)
                .addCell(telCell)
                .addCell(emailCell)
                .addCell(userCell2)
                .addCell(areaCell2)
                .addCell(telCell2)
                .addCell(emailCell2);

        Paragraph headersTableContainer = PdfFunctions.createParagraph().add(headersTable).setPadding(5f);
        Paragraph uacTableContainer = PdfFunctions.createParagraph().add(userTable).setPadding(5f);
        Cell headersTableCell = PdfFunctions.createCell().add(headersTableContainer).setBorderBottom(new SolidBorder(1.2f));
        Cell uacTableCell = PdfFunctions.createCell().add(uacTableContainer);

        Table containerTable = new Table(1).useAllAvailableWidth();
        containerTable.addCell(headersTableCell).addCell(uacTableCell);

        Cell containerTableCell = PdfFunctions.createCell().add(containerTable);
        containerTableCell.setNextRenderer(new RoundBorderCell(containerTableCell));

        Table tableBordered = new Table(1).useAllAvailableWidth().addCell(containerTableCell).setMarginTop(5f);
        document.add(tableBordered);

        ///Contenido- Incidencia
        document.add(new Paragraph(" "));
        document.add(PdfFunctions.createParagraph().setTextAlignment(TextAlignment.LEFT).add(
                PdfFunctions.createText("Incidente", 11 )).setFont(resources.getMonserratBold())
        );
        Paragraph incidenceContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText(ticket.getIncidence(), 12 )).setFont(resources.getMonserratBold());
        Cell incidenceCell = PdfFunctions.createCell().add(incidenceContainer).setPaddingTop(PdfFunctions.cmToPoints(0.06f)).setPaddingBottom(PdfFunctions.cmToPoints(0.1f));
        Table incidenceTable = new Table(UnitValue.createPercentArray(new float[]{100}))
                .useAllAvailableWidth()
                .addCell(incidenceCell);

        //Detalle Inicidencia

        Paragraph deviceContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Equipo: Laptop", 10 )).setFont(resources.getMonserrat());
        Paragraph markContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Marca: Hp", 10 )).setFont(resources.getMonserrat());
        Paragraph modelContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Modelo: oioiwoei", 10 )).setFont(resources.getMonserrat());

        String priority=ticket.getPriority()== 1  ? "Alta": ticket.getPriority()== 2 ? "Media":"Baja";
        String process= ticket.getProcess()== 1  ? "En Area": ticket.getProcess()== 2 ? "En sitio":"En linea";
        Paragraph priorityContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Prioridad: " +priority, 10 )).setFont(resources.getMonserrat());
        Paragraph processContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Proceso: "+process, 10 )).setFont(resources.getMonserrat());
        Paragraph assignedContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Asignado: "+ticket.getAttendedBy(), 10 )).setFont(resources.getMonserrat());

        String status= ticket.getStatus()== 1  ? "Pendiente": ticket.getStatus()== 2 ? "En Proceso":ticket.getStatus()== 3 ? "Terminado":"Cancelado";
        String dateStatus= AppFuntions.formatToDate(ticket.getDateStatus());
        Paragraph statusContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Estado: "+status, 10 )).setFont(resources.getMonserrat());
        Paragraph dateStatusContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Fecha estado: "+dateStatus, 10 )).setFont(resources.getMonserrat());
        Paragraph terminateByContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText("Terminado: "+ticket.getAttendedBy(), 10 )).setFont(resources.getMonserrat());

        Cell deviceCell = PdfFunctions.createCell().add(deviceContainer);
        Cell markCell = PdfFunctions.createCell().add(markContainer);
        Cell modelCell = PdfFunctions.createCell().add(modelContainer);

        Cell priorityCell = PdfFunctions.createCell().add(priorityContainer);
        Cell processCell = PdfFunctions.createCell().add(processContainer);
        Cell assignedCell = PdfFunctions.createCell().add(assignedContainer);

        Cell statusCell = PdfFunctions.createCell().add(statusContainer);
        Cell dateStatusCell = PdfFunctions.createCell().add(dateStatusContainer);
        Cell terminateByCell = PdfFunctions.createCell().add(terminateByContainer);

        Table incidenTable = new Table(UnitValue.createPercentArray(new float[]{25, 25, 25}))
                .useAllAvailableWidth()
                .addCell(deviceCell)
                .addCell(markCell)
                .addCell(modelCell)
                .addCell(priorityCell)
                .addCell(processCell)
                .addCell(assignedCell)
                .addCell(statusCell)
                .addCell(dateStatusCell).
                addCell(terminateByCell);

        Paragraph incidenceTableContainer = PdfFunctions.createParagraph().add(incidenceTable).setPadding(5f);
        Paragraph detailTableContainer = PdfFunctions.createParagraph().add(incidenTable).setPadding(5f);

        Cell incidenceTableCell = PdfFunctions.createCell().add(incidenceTableContainer).setBorderBottom(new SolidBorder(1.2f));
        Cell detailTableCell = PdfFunctions.createCell().add(detailTableContainer);

        Table incidenceDetailTable = new Table(1).useAllAvailableWidth();
        incidenceDetailTable.addCell(incidenceTableCell ).addCell(detailTableCell);

        Cell renderTableCell = PdfFunctions.createCell().add(incidenceDetailTable);
        renderTableCell.setNextRenderer(new RoundBorderCell(renderTableCell));

        Table incidenceTableBordered = new Table(1).useAllAvailableWidth().addCell(renderTableCell).setMarginTop(5f);
        document.add(incidenceTableBordered);

        document.add(new Paragraph(" "));
        document.add(PdfFunctions.createParagraph().setTextAlignment(TextAlignment.LEFT).add(
                PdfFunctions.createText("Comentario", 11 )).setFont(resources.getMonserratBold())
        );
        Paragraph commentContainer = PdfFunctions.createParagraph().add(PdfFunctions.createText(ticket.getObservation(), 12 )).setFont(resources.getMonserratBold());
        Cell commentCell = PdfFunctions.createCell().add(commentContainer).setPaddingTop(PdfFunctions.cmToPoints(0.06f)).setPaddingBottom(PdfFunctions.cmToPoints(0.1f));
        commentCell.setNextRenderer(new RoundBorderCell(commentCell));
        Table comentTable = new Table(UnitValue.createPercentArray(new float[]{100}))
                .useAllAvailableWidth()
                .addCell(commentCell);

        document.add(comentTable);
        document.close();
        document.getPdfDocument().close();
        return baos.toByteArray();
    }
}
