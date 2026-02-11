package game;

import game.parts.Card;
import game.parts.DeckMediator;
import networking.ServerService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class PlayService {

    // Dependencies
    private final ServerService server;
    private final DeckMediator deckMediator;
    private final PlayerMediator playerMediator;
    private final int winCondition;

    // Game State
    private Card currGreenApple;
    private final List<PlayedCard> playedApples = new ArrayList<>();
    private Player winner = null;
    private boolean hasWinner = false;
    private PlayedCard roundWinningCard;

    public class PlayedCard {
        private final int playerId;
        private final Card card;

        PlayedCard(int playerId, Card card) {
            this.playerId = playerId;
            this.card = card;
        }
        public int getPlayerId(){
            return this.playerId;
        }
        public Card getCard(){
            return this.card;
        }
    }

    public PlayService(ServerService server, DeckMediator deckMediator, PlayerMediator playerMediator, int winCondition) {
        this.server = server;
        this.deckMediator = deckMediator;
        this.playerMediator = playerMediator;
        this.winCondition = winCondition;
        
    }


    public void drawGreenApple() {
        // Logic
        currGreenApple = deckMediator.drawFromGreenDeck();
        
        // Networking 
        server.broadcastNewRound(currGreenApple);
    }

    public void chooseRedApples() {
     //   playedApples.clear();

        // Distribution Phase
        distributeHandsToPlayers();
        // Collection Phase
        Map<Integer, String> responses = server.collectPlayerApples();
        // Processing Phase
        processPlayerSelections(responses);
    }

    private void distributeHandsToPlayers() {
        for (Player p : playerMediator.getPlayers()) {
            if (p.isJudge()) {
                server.sendJudgeWaitingMessage(p.getId());
            } else {
                server.sendHandToPlayer(p.getId(), p.getHand()); 
            }
        }
    }

    private void processPlayerSelections(Map<Integer, String> responses) {
        int judgeID = playerMediator.getJudge().getId();
        for (Map.Entry<Integer, String> entry : responses.entrySet()) {
            int playerID = entry.getKey(); 
            if (playerID == judgeID) {
                continue;
            } else {
                try {
                    String inputIndex = entry.getValue();
                    int handIndex = Integer.parseInt(inputIndex);
                    Card playedCard = playerMediator.playPlayerCard(playerID, handIndex);
                    if (playedCard != null) {
                        playedApples.add(new PlayedCard(playerID, playedCard));
                    }
                } catch (Exception e) {
                    // Error handling logic
                }
            }
        }
    }

    public void printSelectedApples() {
        Collections.shuffle(playedApples);
        server.sendPlayedApplesToClients(playedApples);
    }



    public void judgeApples() {
        Player judge = playerMediator.getJudge();

        // Notify non-judges to wait
        server.sendWaitForJudge(judge.getId());

        // Ask the judge specifically
        String response = server.askJudge(judge.getId());
        
        // Process Decision
        processJudgeDesicion(response);
    }

    private void processJudgeDesicion(String response){
         try {
            int winningIndex = Integer.parseInt(response);
            if (winningIndex >= 0 && winningIndex < playedApples.size()) {
                roundWinningCard = playedApples.get(winningIndex);
            }
        } catch (NumberFormatException e) {
            System.err.println("Judge sent invalid format: " + response);
        }
    }

    public void rewardPlayer() {
        if (this.roundWinningCard != null) {
            int winnerId = this.roundWinningCard.playerId;
            
            // Actually add the score 
            playerMediator.addPlayerScore(winnerId);
            
            // Feedback
            int winnerScore = playerMediator.getPlayerScore(winnerId);
            server.broadcastRoundWinner(winnerId, winnerScore);
            
            // 3. Clean up
            this.roundWinningCard = null;
        } else {
            System.err.println("Error: rewardPlayer called but no round winner was set!");
        }

    }


    public void discardPlayedApples() {
        // Clear local tracking
        playedApples.clear();
    }


    public void dealNewRedApples() {
        for (int i = 0; i < playerMediator.getPlayers().size(); i++) {
            while (playerMediator.getPlayerHand(i).size() < 7) {
                try {
                    // Draw new card
                    Card newCard = deckMediator.drawFromRedDeck();
                    
                    // Give it to player
                    playerMediator.drawCardForPlayer(newCard, i);

                    // Notify client
                    server.dealNewCard(i,newCard);
                    
                } catch (RuntimeException e) {
                    System.out.println("Red Deck is empty! Cannot deal more cards.");
                    break;
                }

            }

        }

    }

    public void selectNextJudge() {
        playerMediator.rotateJudge();
        
        // Notify everyone of the new judge
        Player newJudge = playerMediator.getJudge();
        server.broadcastNewJudgedChosen(newJudge.getId());

    }

    public void checkForWinner() {
        if (playerMediator.checkForWinner(winCondition)) {
            this.winner = playerMediator.getWinner(winCondition);
            this.hasWinner = true;
        }
    }


    public void hasWinner(){
        if (this.winner != null) {
            server.gameOver(winner);
        
    } else {
        System.err.println("Error: WINNER state reached but winner variable is null.");
    }
    }
    // --- Getters used by StateMachine or Tests ---
    
    public boolean getHasWinner() {
        return hasWinner;
    }

    public Card getCurrnetGreenCard(){
        return currGreenApple;
    }

    public Player getWinner() {
        return winner;
    }
    public List<PlayedCard> getPlayedApples(){
        return playedApples;
    }
    public PlayedCard getRoundWinningCard(){
        return roundWinningCard;
    }
    public void setRoundWinner(PlayedCard card){
        this.roundWinningCard = card;
    }
}
