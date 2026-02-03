package game;

import game.parts.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {
    private final int id;
    private int score;
    private boolean isJudge;
    private final ArrayList<Card> hand = new ArrayList<>();

    public Player(int id) {
        this.id = id;
        this.score = 0;
        this.isJudge = false;
    }

  
    public void addCard(Card card) {
        if (card != null) {
            hand.add(card);
        }
    }

    public void removeCard(Card card) {
        hand.remove(card);
    }
    
    public Card removeCard(int index) {
        if (index >= 0 && index < hand.size()) {
            return hand.remove(index);
        }
        return null;
    }

    public List<Card> getHand() {
        return Collections.unmodifiableList(hand);
    }

    public int getId() { return id; }
    
    public int getScore() { return score; }
    public void incrementScore() { this.score++; }

    public boolean isJudge() { return isJudge; }
    public void setJudge(boolean isJudge) { this.isJudge = isJudge; }
}