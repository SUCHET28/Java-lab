import java.net.*;
import java.io.*;
import java.util.Scanner;

public class ProductClient {

    public static void main(String[] args) {

        try (
            Socket socket = new Socket("localhost", 5000);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("Connected to product server.");

            System.out.print("Enter product code: ");
            String code = scanner.nextLine();

            // Send product code to server
            output.println(code);

            // Receive server response
            String response = input.readLine();

            System.out.println("Server Response: " + response);

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}