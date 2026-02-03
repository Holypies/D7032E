package game;

import networking.ClientService;
import networking.ServerService;
import java.util.Scanner;

public class Apples2Apples {
    private final GameEngineFactory engineFactory = new GameEngineFactory();
    private final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        new Apples2Apples().run();
    }

    public void run() {
        System.out.println("--- APPLES TO APPLES ---\n1. Host\n2. Join");
        String choice = scanner.nextLine();

        try {
            if ("1".equals(choice)) {
                handleHost();
            } else {
                handleClient();
            }
        } catch (Exception e) {
            System.err.println("Fatal Error: " + e.getMessage());
        }
    }

    private void handleHost() throws Exception {
        System.out.print("Enter Max Players (4-8): ");
        int total = Integer.parseInt(scanner.nextLine());

        // Networking setup
        ServerService server = new ServerService();
        new Thread(() -> server.start(8080, total)).start();
        new Thread(() -> new ClientService().start("localhost", 8080)).start();

        // Orchestration via encapsulated components
        new LobbyManager(server, scanner).runLobby(total);
        engineFactory.assemble(total, server);
        
        System.out.println("Game Engine Started.");
    }

    private void handleClient() {
        System.out.print("Enter Host IP (default localhost): ");
        String host = scanner.nextLine();
        if (host.isEmpty()) host = "localhost";
        
        new ClientService().start(host, 8080);
    }
}