package game;

import game.parts.Card;


import java.util.ArrayList;
import java.util.List;

public class PlayerMediator {
    private final ArrayList<Player> players = new ArrayList<>();

    public PlayerMediator(int totalPlayers) {
        for (int i = 0; i < totalPlayers; i++) {
            players.add(new Player(i));
        }
        
        if (!players.isEmpty()) {
            int rand = (int)(Math.random() * players.size());
            players.get(rand).setJudge(true);
        }
    }

    public void drawCardForPlayer(Card card, int playerId) {
        getPlayer(playerId).addCard(card);
    }

    public void addPlayerScore(int playerId) {
        getPlayer(playerId).incrementScore();
    }

    public ArrayList<Card> getPlayerHand(int playerId) {
        return new ArrayList<>(getPlayer(playerId).getHand());
    }

    public Player getJudge() {
        for (Player p : players) {
            if (p.isJudge()) {
                return p;
            }
        }

        return players.get(0);
    }

    public void rotateJudge() {
        for (int i = 0; i < players.size(); i++) {
            if (players.get(i).isJudge()) {

                players.get(i).setJudge(false);
                
                int nextIndex = (i + 1) % players.size();
                players.get(nextIndex).setJudge(true);
            
                break; 
            }
        }
    }

    public Player getPlayer(int index) {
        if (index >= 0 && index < players.size()) {
            return players.get(index);
        }
        throw new IllegalArgumentException("Invalid Player ID: " + index);
    }

    public List<Player> getPlayers() {
        return players;
    }
    public Card playPlayerCard(int playerID, int cardIndex){
        return players.get(playerID).getHand().get(cardIndex);
    }
    public int getPlayerScore(int id){
        return players.get(id).getScore();
    }
    public boolean checkForWinner(int winCondition){
        for (int i = 0; i<players.size();i++) {
            if (players.get(i).getScore() >= winCondition) {
                return true;
            }
        }
        return false;
    }
    public Player getWinner(int winCondition){
        for (int i = 0; i<players.size();i++) {
            if (players.get(i).getScore() >= winCondition) {
                return players.get(i);
            }
        }
        return null;
    }
}