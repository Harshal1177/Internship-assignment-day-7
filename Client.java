import java.io.*;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {

        String serverIP = "192.168.137.1";
        int port = 5000;

        try (Socket socket = new Socket(serverIP, port)) {

            System.out.println("Connected to Server!");

            BufferedReader input = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter output = new PrintWriter(
                socket.getOutputStream(), true);

            Scanner sc = new Scanner(System.in);

            Thread receive = new Thread(() -> {
                try {
                    String message;
                    while ((message = input.readLine()) != null) {
                        System.out.println("\nServer: " + message);
                        System.out.print("You: ");
                    }
                } catch (IOException e) {
                    System.out.println("Server disconnected.");
                }
            });

            receive.setDaemon(true);
            receive.start();

            System.out.println("Start chatting. Type exit to quit.");

            while (true) {
                System.out.print("You: ");
                String message = sc.nextLine();

                output.println(message);

                if (message.equalsIgnoreCase("exit")) {
                    break;
                }
            }

        } catch (IOException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
    }
}