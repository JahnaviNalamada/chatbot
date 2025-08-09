package client;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class ClientMain {
    public static void main(String[] args) {
        BufferedReader console = new BufferedReader(new InputStreamReader(System.in));
        try {
            System.out.print("Enter your name: ");
            String name = console.readLine();
            ChatClient client = new ChatClient("localhost", 12345, name);

            String message;
            while ((message = console.readLine()) != null) {
                if (message.equalsIgnoreCase("/quit")) {
                    client.closeConnection();
                    break;
                }
                client.sendMessage(message);
            }
        } catch (IOException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }
}