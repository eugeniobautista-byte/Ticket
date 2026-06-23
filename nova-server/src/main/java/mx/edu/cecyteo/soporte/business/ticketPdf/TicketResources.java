package mx.edu.cecyteo.soporte.business.ticketPdf;

import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.layout.element.Image;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class TicketResources {
    private PdfFont monserrat;
    private PdfFont monserratBold;
    private Image logoCecyte;
}
