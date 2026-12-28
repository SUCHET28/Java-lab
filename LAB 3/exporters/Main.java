package exporters;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Document Export Service");
        System.out.println("1. PDF");
        System.out.println("2. CSV");
        System.out.println("3. Text");

        System.out.print("Select export format: ");
        int choice = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter document content: ");
        String content = sc.nextLine();

        Exportable exporter;

        switch (choice) {
            case 1:
                exporter = new PDFExporter();
                break;

            case 2:
                exporter = new CSVExporter();
                break;

            case 3:
                exporter = new TextExporter();
                break;

            default:
                System.out.println("Invalid export format!");
                sc.close();
                return;
        }

        exporter.exportDocument(content);

        sc.close();
    }
}