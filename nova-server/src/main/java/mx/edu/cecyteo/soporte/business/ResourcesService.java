package mx.edu.cecyteo.soporte.business;


import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.layout.element.Image;
import mx.edu.cecyteo.soporte.business.ticketPdf.TicketResources;
import mx.edu.cecyteo.soporte.shared.AppException;
import mx.edu.cecyteo.soporte.shared.Messages;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.net.MalformedURLException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Service
public class ResourcesService {
    @Value("${resourcesdirectory}") private String resourceDirectory;
    public PdfFont getMontserrat() {
        try {
            String fontPath = Paths.get(resourceDirectory, "Montserrat.ttf").toString();
            return PdfFontFactory.createFont(fontPath, true);
        } catch (IOException e) {
            throw new AppException(Messages.pdfResource_fileNotFound);
        }
    }

    public PdfFont getMontserratBold() {
        try {
            String fontPath = Paths.get(resourceDirectory, "MontserratBold.ttf").toString();
            return PdfFontFactory.createFont(fontPath, true);
        } catch (IOException e) {
            throw new AppException(Messages.pdfResource_fileNotFound);
        }
    }

    public byte[] getConstruyetPdf() {
        try {
            return Files.readAllBytes(Paths.get(resourceDirectory, "Construyet.pdf"));
        } catch (IOException e) {
            throw new AppException(Messages.pdfResource_fileNotFound);
        }
    }

    public Image getLogoCecyte() {
        try {
            String imagePath = Paths.get(resourceDirectory, "LogoCecyte.png").toString();
            float height = PdfFunctions.cmToPoints(1.5f);

            Image logoCecyte = new Image(ImageDataFactory.create(imagePath));
            //logoCecyte.setFixedPosition(PdfFunctions.cmToPoints(1.5f), PdfFunctions.cmToPoints(26f));
            logoCecyte.setHeight(height);
            logoCecyte.setWidth(PdfFunctions.cmToPoints(18.4f));
            logoCecyte.setMargins(0f,2f,0f,2f);

            return logoCecyte;
        } catch (MalformedURLException e) {
            throw new AppException(Messages.pdfResource_fileNotFound);
        }

    }

    public TicketResources getTicketResources(){
        return TicketResources.builder().monserrat(getMontserrat()).monserratBold(getMontserratBold()).logoCecyte(getLogoCecyte()).build();
    }
}
