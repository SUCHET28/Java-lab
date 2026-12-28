import java.net.*;
import java.io.*;
import java.util.*;

public class ProductServer {

    public static void main(String[] args) {

        Map<String, String> products = new HashMap<>();

        // Predefined product catalogue
        products.put("P101", "Laptop - Rs. 55000");
        products.put("P102", "Keyboard - Rs. 1200");
        products.put("P103", "Mouse - Rs. 600");
        products.put("P104", "Monitor - Rs. 12000");

        try (ServerSocket serverSocket = new ServerSocket(5000)) {

            System.out.println("Product server started.");
            System.out.println("Waiting for client...");

            try (
                Socket socket = serverSocket.accept();
                BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
                );
                PrintWriter output = new PrintWriter(
                    socket.getOutputStream(), true
                )
            ) {
                System.out.println("Client connected.");

                String code = input.readLine();

                System.out.println("Received product code: " + code);

                String product = products.get(code.toUpperCase());

                if (product != null) {
                    output.println("Product found: " + product);
                } else {
                    output.println("Product not found.");
                }

                System.out.println("Response sent to client.");
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}