package game;

import networking.ServerService;
import java.util.Scanner;

public class LobbyManager {
    private final ServerService server;
    private final Scanner scanner;

    public LobbyManager(ServerService server, Scanner scanner) {
        this.server = server;
        this.scanner = scanner;
    }

    public void runLobby(int totalPlayers) {
        System.out.println("\n[LOBBY] Waiting for players... ('start' to force, 'status' for info)");
        while (true) {
            if (server.getConnectedHumanCount() >= totalPlayers) break;

            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("start")) break;
            if (input.equalsIgnoreCase("status")) {
                System.out.println("Connected: " + server.getConnectedHumanCount() + "/" + totalPlayers);
            }
        }
        server.stopAcceptingAndFillBots(totalPlayers);
    }
}