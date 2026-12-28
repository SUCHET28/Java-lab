import java.net.*;
import java.io.*;
import java.util.Scanner;

public class GroupChatClient {

    public static void main(String[] args) {

        try (
            Socket socket = new Socket("localhost", 5002);

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true
            );

            Scanner scanner = new Scanner(System.in)
        ) {

            System.out.println("Connected to group chat.");

            System.out.print("Enter your username: ");
            String username = scanner.nextLine();

            // Send username to server
            output.println(username);

            // Thread to receive messages continuously
            Thread receiver = new Thread(() -> {
                try {
                    String message;

                    while ((message = input.readLine()) != null) {
                        System.out.println(message);
                    }

                } catch (IOException e) {
                    System.out.println("Disconnected from server.");
                }
            });

            receiver.setDaemon(true);
            receiver.start();

            System.out.println("Type messages. Enter 'bye' to exit.");

            // Main thread sends messages
            while (true) {

                String message = scanner.nextLine();

                output.println(message);

                if (message.equalsIgnoreCase("bye")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
        }
    }
}