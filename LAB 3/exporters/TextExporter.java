package exporters;

public class TextExporter implements Exportable {

    @Override
    public void exportDocument(String content) {
        System.out.println("Exporting document as Text...");
        System.out.println("Text Content: " + content);
    }
}