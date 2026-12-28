class DownloadTask extends Thread {

    String fileName;

    DownloadTask(String fileName) {
        this.fileName = fileName;
    }

    public void run() {
        System.out.println(fileName + " download started.");

        try {
            // Simulate downloading
            Thread.sleep(2000);

            System.out.println(fileName + " downloaded successfully.");

        } catch (InterruptedException e) {
            System.out.println(fileName + " download interrupted.");
            Thread.currentThread().interrupt();
        }
    }
}

public class ConcurrentDownloadManager {
    public static void main(String[] args) {

        DownloadTask t1 = new DownloadTask("File1.pdf");
        DownloadTask t2 = new DownloadTask("File2.jpg");
        DownloadTask t3 = new DownloadTask("File3.zip");
        DownloadTask t4 = new DownloadTask("File4.mp4");

        // Start all download threads
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            // Wait until all downloads are completed
            t1.join();
            t2.join();
            t3.join();
            t4.join();

        } catch (InterruptedException e) {
            System.out.println("Download manager interrupted.");
            Thread.currentThread().interrupt();
            return;
        }

        System.out.println("\nDownload Summary:");
        System.out.println("Total Files: 4");
        System.out.println("All downloads completed successfully.");
    }
}