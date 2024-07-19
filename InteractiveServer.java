import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class InteractiveServer {
    private static List<Socket> clients = new ArrayList<>();
    private static List<String> clientsUsername = new ArrayList<>();

    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(5000);
            System.out.println("Server started Waiting for connections...");
            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("Client connected.");

                clients.add(clientSocket);
                Thread clientThread = new Thread(() -> handleClient(clientSocket));
                clientThread.start();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket) {
        try {
            BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true);
            
            while (true) {
                String clientUsername = in.readLine();
                if(clientsUsername.contains(clientUsername)){
                    out.println(false);
                }
                else{
                    clientsUsername.add(clientUsername);
                    out.println("user add succesfully");
                }
                //     if (recipientId.equalsIgnoreCase("exit")) {
            //         break;
            //     }

            //     try {
            //         int recipientIndex = Integer.parseInt(recipientId) - 1;

            //         if (recipientIndex >= 0 && recipientIndex < clients.size()) {
            //             Socket recipientSocket = clients.get(recipientIndex);
            //             BufferedReader recipientIn = new BufferedReader(new InputStreamReader(recipientSocket.getInputStream()));
            //             PrintWriter recipientOut = new PrintWriter(recipientSocket.getOutputStream(), true);

            //             out.println("Chat started with user " + (recipientIndex + 1) + ". Enter 'exit' to end the chat.");

            //             while (true) {
            //                 message = in.readLine();

            //                 if (message.equalsIgnoreCase("exit")) {
            //                     break;
            //                 }

            //                 recipientOut.println("User " + currentClientId + " sent: " + message);
            //             }

            //             out.println("Chat ended with user " + (recipientIndex + 1));
            //         } else {
            //             out.println("Invalid user ID. Please try again.");
            //         }
            //     } catch (NumberFormatException e) {
            //         out.println("Invalid input. Please enter a valid user ID or 'exit' to quit.");
            //     }
            }

            // Client disconnected
            // System.out.println("Client disconnected.");

            // Remove the client from the list of connected clients
            // clients.remove(clientSocket);
            // clientsId.remove(Integer.valueOf(currentClientId));
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}