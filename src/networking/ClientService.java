package networking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ClientService {
    private Socket socket;
    private PrintWriter out;
    private BufferedReader in;

    public void start(String host, int port) {
        try {
            socket = new Socket(host, port);
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            // Separate Thread for listening to Server Commands
            new Thread(this::listenFromServer).start();

            // Main Thread handles User Input
            handleUserInput();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void listenFromServer() {
    try {
        String serverCommand;
        while ((serverCommand = in.readLine()) != null) {
            
            // 1. Handle Hand Data (The bug fix)
            if (serverCommand.startsWith("HAND::")) {
                System.out.println("\n--- YOUR HAND ---");
                String rawData = serverCommand.substring(6); // Remove "HAND::"
                String[] cards = rawData.split("\\|");       // Split by pipe '|'
                
                for (String cardStr : cards) {
                    // cardStr looks like "0=Absurd - (ridiculous)"
                    // We replace the '=' with ') ' for a nice list like "0) Absurd..."
                    System.out.println(cardStr.replace("=", ") "));
                }
                System.out.println("-----------------");
            
            // 2. Handle Judge Selection Data
            } else if (serverCommand.startsWith("JUDGING_POOL::")) {
                 System.out.println("\n--- JUDGING POOL ---");
                 String rawData = serverCommand.substring(14);
                 String[] cards = rawData.split("\\|");
                 for (String cardStr : cards) {
                     System.out.println(cardStr.replace("=", ") "));
                 }

            // 3. Handle Generic Commands
            } else if (serverCommand.equals("CMD_SELECT_APPLE")) {
                System.out.print(">> Please type the number of the card you want to play: ");
            
            } else if (serverCommand.startsWith("MSG::")) {
                System.out.println("[GAME] " + serverCommand.substring(5));

            } else {
                // Default fallback
                System.out.println("[SERVER]: " + serverCommand);
            }
        }
    } catch (IOException e) {
        System.out.println("Disconnected from server.");
    }
}

    private void handleUserInput() {
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                String input = scanner.nextLine();
                if (out != null) {
                    out.println(input); // Send to server
                }
            }
        }
    }
}