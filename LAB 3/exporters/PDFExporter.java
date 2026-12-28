package exporters;

public class PDFExporter implements Exportable {

    @Override
    public void exportDocument(String content) {
        System.out.println("Exporting document as PDF...");
        System.out.println("PDF Content: " + content);
    }
}