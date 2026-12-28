import java.net.*;
import java.io.*;

public class CalculatorServer {

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(5001)) {

            System.out.println("Calculator server started.");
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

                String operation = input.readLine();
                String first = input.readLine();
                String second = input.readLine();

                try {
                    double a = Double.parseDouble(first);
                    double b = Double.parseDouble(second);

                    double result;

                    switch (operation) {

                        case "+":
                            result = a + b;
                            break;

                        case "-":
                            result = a - b;
                            break;

                        case "*":
                            result = a * b;
                            break;

                        case "/":
                            if (b == 0) {
                                output.println(
                                    "Error: Division by zero is not allowed."
                                );
                                return;
                            }
                            result = a / b;
                            break;

                        default:
                            output.println("Error: Invalid operation.");
                            return;
                    }

                    output.println("Result: " + result);

                } catch (NumberFormatException e) {
                    output.println("Error: Invalid number entered.");
                }
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }
}