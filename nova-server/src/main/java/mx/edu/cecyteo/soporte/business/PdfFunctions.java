package mx.edu.cecyteo.soporte.business;

import com.itextpdf.kernel.geom.Rectangle;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.layout.LayoutArea;
import com.itextpdf.layout.layout.LayoutContext;
import com.itextpdf.layout.layout.LayoutResult;
import com.itextpdf.layout.renderer.IRenderer;

public class PdfFunctions {
    public static float cmToPoints(float cm) {
        return 72f * cmToInches(cm);
    }

    public static float cmToInches(float cm) {
        return cm / 2.54f;
    }

    public static float inchesToPoints(float inches) {
        return 72f * inches;
    }

    public static Paragraph createParagraph() {
        return new Paragraph().setMargin(0f).setMultipliedLeading(0.85f);
    }

    public static Cell createCell() {
        return new Cell().setBorder(Border.NO_BORDER).setMargin(0f).setPadding(0f);
    }

    public static Cell createCell(Integer colspan) {
        return new Cell(1, colspan).setBorder(Border.NO_BORDER).setMargin(0f).setMargin(0f).setPadding(0f);
    }

    public static float getHeight(Document document, IElement paragraph) {
        float f = inchesToPoints(8.5f) - 2 * cmToInches(1f);
        IRenderer paragraphRenderer = paragraph.createRendererSubTree();
        LayoutResult result = paragraphRenderer.setParent(document.getRenderer()).
                layout(new LayoutContext(new LayoutArea(1, new Rectangle(f, 1000))));
        return result.getOccupiedArea().getBBox().getHeight();
    }


    public static Text createText(String string, float fontSize) {
        return new Text(string).setFontSize(fontSize);
    }

}
