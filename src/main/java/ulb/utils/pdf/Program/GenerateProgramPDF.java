package ulb.utils.pdf.Program;

import com.itextpdf.io.image.ImageData;
import com.itextpdf.io.image.ImageDataFactory;
import com.itextpdf.kernel.colors.Color;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.element.Image;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.properties.HorizontalAlignment;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import java.io.FileNotFoundException;
import java.net.MalformedURLException;
import ulb.models.Exercise.ExerciseProgram;
import ulb.models.Program.Program;
import ulb.utils.pdf.PDFGenerator;

public class GenerateProgramPDF implements PDFGenerator {

    final private Program program;

    final private String path;

    public GenerateProgramPDF(Program program, String path) {
        this.program = program;
        this.path = path;
    }

    @Override
    public void generatePdf() throws FileNotFoundException {
        // Generate the PDF
        PdfWriter writer = new PdfWriter(this.path);
        PdfDocument pdf = new PdfDocument(writer);
        pdf.setDefaultPageSize(PageSize.A4);
        Document document = new Document(pdf);
        this.generateProgramHeader(document);
        this.lineBreak(document);
        this.addImageToPDF(document);
        this.lineBreak(document);
        this.generateDescription(document);
        this.lineBreak(document);
        this.generateExercises(document);
        document.close();
    }

    /**
     * Method come from :
     * <a
     * href="https://kb.itextpdf.com/itext/how-to-align-two-paragraphs-to-the-left-and-right-">...</a>
     *
     * @param paragraph the paragraph to add to a cell
     * @return a cell with the paragraph
     */
    public Cell getCell(Paragraph paragraph, TextAlignment alignment) {
        Cell cell = new Cell().add(paragraph);
        cell.setTextAlignment(alignment);
        cell.setBorder(Border.NO_BORDER);
        return cell;
    }

    /**
     * Add the exercises table to the document
     *
     * @param document the document to add the exercises to
     */
    private void generateExercises(Document document) {
        Table table = new Table(3);
        table.setWidth(UnitValue.createPercentValue(100));
        table.addHeaderCell("Exercice");
        table.addHeaderCell("Repetitions");
        table.addHeaderCell("Temps de repos");
        for (ExerciseProgram exercise : this.program.getSeries()) {
            table.addCell(exercise.getName());
            table.addCell(String.valueOf(exercise.getRepetition()));
            table.addCell(String.valueOf(exercise.getPause()));
        }
        document.add(table);
    }

    /**
     * Add a line break to the document
     *
     * @param document the document to add the line break to
     */
    private void lineBreak(Document document) { document.add(new Paragraph("\n")); }

    /**
     * Add the program's image to the document
     *
     * @param document the document to add the image to
     */
    private void addImageToPDF(Document document) {
        try {
            ImageData data = ImageDataFactory.create(this.program.getImagePath());
            Image image = new Image(data);
            float pageWidth = document.getPdfDocument().getDefaultPageSize().getWidth();
            float pageHeight = document.getPdfDocument().getDefaultPageSize().getHeight();
            image.scaleToFit(pageWidth / 3, pageHeight / 3);
            image.setHorizontalAlignment(HorizontalAlignment.CENTER);
            document.add(image);
        } catch (MalformedURLException e) {
            // No image found. Do nothing.
        }
    }

    /**
     * Add the program title to the document
     *
     * @param document the document to add the header to
     */
    private void generateProgramHeader(Document document) {
        Table t = new Table(2);
        Paragraph title = new Paragraph(this.program.getName()).setBold().setFontSize(21);
        Paragraph difficulty = this.generateDifficulty();
        t.addCell(getCell(title, TextAlignment.LEFT));
        t.addCell(getCell(difficulty, TextAlignment.RIGHT));
        t.setBorder(Border.NO_BORDER);
        document.add(t);
    }

    /**
     * Add the program's description to the document
     *
     * @param document the document to add the description to
     */
    private void generateDescription(Document document) {
        Paragraph description = new Paragraph(this.program.getDescription());
        description.setTextAlignment(TextAlignment.JUSTIFIED);
        document.add(description);
    }

    /**
     * Generate a paragraph with the difficulty of the program and change the color depending on the
     * difficulty
     *
     * @return a paragraph with the difficulty of the program
     */
    private Paragraph generateDifficulty() {
        String text;
        Color fontColor = switch (this.program.getDifficulty()){case 1 -> {text = "Très Facile";
        yield new DeviceRgb(0, 153, 255);
    }

            case 2 -> {
                text = "Facile";
                yield new DeviceRgb(153, 204, 0);
            }
            case 3 -> {
                text = "Moyen";
                yield new DeviceRgb(255, 204, 102);
            }
            case 4 -> {
                text = "Difficile";
                yield new DeviceRgb(255, 80, 80);
            }
            case 5 -> {
                text = "Impossible";
                yield new DeviceRgb(153, 0, 204);
            }
            default -> {
                text = "Inconnu";
                yield ColorConstants.BLACK;
            }
        };
        Paragraph difficulty = new Paragraph(" " + text);
        difficulty.setFontColor(fontColor);
        difficulty.setFontSize(21).setBold();
        return difficulty;
    }
}
