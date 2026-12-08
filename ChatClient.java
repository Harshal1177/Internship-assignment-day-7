import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ChatClient {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter Server IP Address: ");
            String serverIP = sc.nextLine();

            Socket socket = new Socket( "192.168.137.1" , 5000);

            System.out.print("Enter Username: ");
            String username = sc.nextLine();

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream()));

            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true);

            out.println(username);

            System.out.println("\nConnected to Chat Server!");
            System.out.println("Type EXIT to leave the chat.");
            System.out.println("-----------------------------");

            Thread receiveThread = new Thread(() -> {
                try {
                    String message;

                    while ((message = in.readLine()) != null) {
                        System.out.println("\n" + message);
                        System.out.print("You: ");
                    }

                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });

            receiveThread.start();

            while (true) {

                String message = sc.nextLine();

                if (message.equalsIgnoreCase("EXIT")) {
                    break;
                }

                out.println(message);
            }

            socket.close();
            sc.close();

            System.out.println("Disconnected from server.");

        } catch (IOException e) {
            System.out.println("Connection Error: " + e.getMessage());
        }
    }
}

