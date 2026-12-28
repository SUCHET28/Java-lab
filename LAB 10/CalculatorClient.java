import java.net.*;
import java.io.*;
import java.util.Scanner;

public class CalculatorClient {

    public static void main(String[] args) {

        try (
            Socket socket = new Socket("localhost", 5001);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("Connected to calculator server.");

            System.out.print("Enter first number: ");
            String a = scanner.nextLine();

            System.out.print("Enter operation (+, -, *, /): ");
            String operation = scanner.nextLine();

            System.out.print("Enter second number: ");
            String b = scanner.nextLine();

            // Send operation and operands
            output.println(operation);
            output.println(a);
            output.println(b);

            // Receive result
            String response = input.readLine();

            System.out.println("Server Response: " + response);

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}