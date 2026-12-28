import java.net.*;
import java.io.*;
import java.util.concurrent.CopyOnWriteArrayList;

public class GroupChatServer {

    // Stores output streams of all connected clients
    private static CopyOnWriteArrayList<PrintWriter> clients =
        new CopyOnWriteArrayList<>();

    public static void main(String[] args) {

        try (ServerSocket serverSocket = new ServerSocket(5002)) {

            System.out.println("Group chat server started.");
            System.out.println("Waiting for clients...");

            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println(
                    "New client connected: " + socket.getInetAddress()
                );

                // Create a separate thread for each client
                ClientHandler handler = new ClientHandler(socket);
                handler.start();
            }

        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    // Broadcast message to all connected clients
    private static void broadcast(String message) {

        for (PrintWriter client : clients) {
            client.println(message);
        }

        System.out.println(message);
    }

    // Handles communication with one client
    static class ClientHandler extends Thread {

        private Socket socket;

        ClientHandler(Socket socket) {
            this.socket = socket;
        }

        public void run() {

            PrintWriter output = null;

            try (
                BufferedReader input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
                )
            ) {

                output = new PrintWriter(
                    socket.getOutputStream(), true
                );

                // First message contains the client's name
                String username = input.readLine();

                if (username == null || username.isBlank()) {
                    return;
                }

                clients.add(output);

                broadcast(username + " joined the chat.");

                String message;

                // Receive and broadcast messages
                while ((message = input.readLine()) != null) {

                    if (message.equalsIgnoreCase("bye")) {
                        break;
                    }

                    broadcast(username + ": " + message);
                }

            } catch (IOException e) {
                System.out.println("Client disconnected.");
            } finally {

                if (output != null) {
                    clients.remove(output);
                }

                try {
                    socket.close();
                } catch (IOException e) {
                    System.out.println("Error closing client socket.");
                }
            }
        }
    }
}