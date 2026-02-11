package networking;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.*;

import game.PlayService.PlayedCard;
import game.Player;
import game.parts.Card;

public class ServerService {
    private ServerSocket serverSocket;
    private final ArrayList<ClientHandler> clients = new ArrayList<>();
    private final Set<Integer> botIds = new HashSet<>(); // Track which IDs are bots
    private final ResponseCoordinator responseCoordinator;
    private boolean accepting = true;

    public ServerService() {
        this.responseCoordinator = new ResponseCoordinator();
    }

    public void start(int port, int maxPlayers) {
        try {
            serverSocket = new ServerSocket(port);
            System.out.println("Server listening on port " + port);

            // Loop until we have max players OR accepting is turned off (game forced start)
            while (accepting && clients.size() < maxPlayers) {
                try {
                    Socket clientSocket = serverSocket.accept();
                    
                    // Assign ID based on current list size
                    int clientId = clients.size();
                    ClientHandler handler = new ClientHandler(clientSocket, clientId, this::handleClientMessage);
                    
                    synchronized (clients) {
                        clients.add(handler);
                    }
                    new Thread(handler).start();
                    System.out.println("Client " + clientId + " connected. (" + clients.size() + "/" + maxPlayers + ")");
                } catch (SocketException e) {
                    // This happens when we close the socket manually to stop waiting
                    System.out.println("Stopped accepting new clients.");
                    break;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Stop waiting for humans and fill the rest with bots
    public void stopAcceptingAndFillBots(int totalSlots) {
        this.accepting = false;
        try {
            // Close socket to break the .accept() block
            if (serverSocket != null && !serverSocket.isClosed()) {
                serverSocket.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }

        // Fill remaining slots
        int currentCount = clients.size();
        int botsNeeded = totalSlots - currentCount;
        
        for (int i = 0; i < botsNeeded; i++) {
            int botId = currentCount + i;
            botIds.add(botId);
            System.out.println("Added Bot as Player " + botId);
        }
    }

    private void handleClientMessage(int clientId, String message) {
        responseCoordinator.receiveResponse(clientId, message);
    }

    // Send command and wait (Handles Bots Automatically)
    public Map<Integer, String> sendCommandAndAwait(String command, boolean waitForAll) {
        int totalPlayers = clients.size() + botIds.size();
        int count = waitForAll ? totalPlayers : 1; 

        responseCoordinator.prepareForResponses(count);

        // Send to Humans
        broadcast(command);
        System.out.println("sent to humans");
        // Handle Bots 
        for (Integer botId : botIds) {
             responseCoordinator.receiveResponse(botId, "0");

        }
        System.out.println();
        // Wait for Humans
        return responseCoordinator.waitForResponses();
    }
    
    // Targeted request 
    public String askPlayer(int playerId, String prompt) {
        // If it's a bot, return "0" immediately without networking
        if (botIds.contains(playerId)) {
            
            return "0";
        }

        // If human, proceed as normal
        responseCoordinator.prepareForResponses(1);
        sendMessageToClient(playerId, prompt);
        Map<Integer, String> result = responseCoordinator.waitForResponses();
        return result.get(playerId);
    }

    public void broadcast(String message) {
        for (ClientHandler client : clients) {
            client.sendMessage(message);
        }
    }
    
    public void sendMessageToClient(int clientId, String message) {
        // Only try to send network messages to actual humans
        if (clientId >= 0 && clientId < clients.size()) {
            clients.get(clientId).sendMessage(message);
        }
    }

    // Returns total count (Humans + Bots)
    public int getPlayerCount() {
        return clients.size() + botIds.size();
    }
    
    // Check purely for the lobby loop
    public int getConnectedHumanCount() {
        return clients.size();
    }
    public void sendJudgeWaitingMessage(int id){
        sendMessageToClient(id, "You are the Judge, wait for the other players to choose cards");
    }

    public void sendHandToPlayer(int id, List<Card> hand){
        // send hand to player
        StringBuilder handMsg = new StringBuilder("HAND::");
        for (int c = 0; c < hand.size(); c++) {
            Card card = hand.get(c);
            handMsg.append(c)
                .append("=")
                .append(card.getTitle())
                .append(" - ")
                .append(card.getDescription())
                .append("|");
        }
        sendMessageToClient(id, handMsg.toString());
    }

    public void sendPlayedApplesToClients(List<PlayedCard> playedApples){
        StringBuilder payload = new StringBuilder("JUDGING_POOL::");
        for (int i = 0; i < playedApples.size(); i++) {
            payload.append(i) // The temporary index for this round
                    .append("=")
                    .append(playedApples.get(i).getCard().getTitle())
                    .append(" - ")              
                    .append(playedApples.get(i).getCard().getDescription()) 
                    .append("|");
        }
        broadcast(payload.toString());
    }
    public void broadcastWinner(PlayedCard roundWinningCard){
        broadcast("ROUND_WINNER::" + roundWinningCard.getPlayerId() + "::" + roundWinningCard.getCard().getTitle());
    }
    public void sendWaitForJudge(int judge){
        for (int i = 0; i<clients.size(); i++) {
            if (i != judge) {
                sendMessageToClient(i, "WAIT_FOR_JUDGE(press enter if single player)");
            }
        }
    }

    public void broadcastRoundWinner(int winnerId,int score){
        broadcast("MSG::Player " + winnerId + " won the Green Apple! (Score: " + score + ")");
    }
    public void dealNewCard(int id, Card newCard){
        sendMessageToClient(id, "DEAL_CARD::" + newCard.getTitle() + " - " + newCard.getDescription());
    }
    public void broadcastNewJudgedChosen(int id){
        broadcast("NEW_JUDGE::" + id);
    }
    public void gameOver(Player winner){
        // Tell all clients game over
        broadcast("GAME_OVER::Winner is Player " + winner.getId() + 
                         " with " + winner.getScore() + " points!");
        new Thread(() -> {
                System.out.println("Shutting down server...");
                System.exit(0);
        }).start();
    }
    public void broadcastNewRound(Card currGreenApple){
        broadcast("NEW_ROUND");
        broadcast("GREEN_APPLE::" + currGreenApple.getTitle() + "::" + currGreenApple.getDescription());

    }
    public String askJudge(int id){
        return askPlayer(id, "JUDGE_CARDS");
    }
    public Map<Integer, String> collectPlayerApples(){
        broadcast("collect apples");
        Map<Integer, String> response = sendCommandAndAwait("WAITING_FOR_SELECTION", true);
        return response;
    }
}