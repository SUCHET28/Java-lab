package exporters;

public class CSVExporter implements Exportable {

    @Override
    public void exportDocument(String content) {
        System.out.println("Exporting document as CSV...");
        System.out.println("CSV Content: " + content);
    }
}