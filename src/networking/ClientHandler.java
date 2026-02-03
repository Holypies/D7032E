package networking;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.function.BiConsumer;

public class ClientHandler implements Runnable {
    private final Socket socket;
    private final int clientID;
    private PrintWriter out;
    private BufferedReader in;
    
    // DIP: Depending on an abstraction (BiConsumer), not the concrete ServerService
    private final BiConsumer<Integer, String> onMessageReceived; 

    public ClientHandler(Socket socket, int clientID, BiConsumer<Integer, String> onMessageReceived) {
        this.socket = socket;
        this.clientID = clientID;
        this.onMessageReceived = onMessageReceived;
    }

    @Override
    public void run() {
        try {
            out = new PrintWriter(socket.getOutputStream(), true);
            in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            String inputLine;

            while ((inputLine = in.readLine()) != null) {
                System.out.println("Client " + clientID + " says: " + inputLine);
                // Notify the listener (Server) without knowing who it is
                if (onMessageReceived != null) {
                    onMessageReceived.accept(clientID, inputLine);
                }
            }
        } catch (IOException e) {
            System.err.println("Client " + clientID + " disconnected.");
        }
    }

    public void sendMessage(String message) {
        if (out != null) {
            out.println(message);
        }
    }

    public int getClientID() { return clientID; }
}