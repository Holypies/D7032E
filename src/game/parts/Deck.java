package game.parts;

import java.util.Collections;
import java.util.Stack;


public interface Deck {
    void shuffleDeck();
    Card drawCard();
    String getType();
}


abstract class Deck_Format implements Deck {
    protected Stack<Card> deck;
    protected String deckType;

    // DIP: We inject the cards, we don't create them here
    Deck_Format(String deckType, Stack<Card> cards) {
        this.deckType = deckType;
        this.deck = cards;
    }

    public void shuffleDeck() {
        Collections.shuffle(this.deck);
    }

    public Card drawCard() {
        if (deck.isEmpty()) {
            throw new RuntimeException("Deck " + deckType + " is empty!");
        }
        return this.deck.pop();
    }

    public String getType() {
        return this.deckType;
    }
    
    // Booch Metric "Sufficiency" improvement
    public boolean isEmpty() {
        return deck.isEmpty();
    }
    
    public int size() {
        return deck.size();
    }
}

// Concrete classes are now tiny
class GreenAppleDeck extends Deck_Format {
    GreenAppleDeck(Stack<Card> cards) {
        super("GreenApples", cards);
    }
}

class RedAppleDeck extends Deck_Format {
    RedAppleDeck(Stack<Card> cards) {
        super("RedApples", cards);
    }
}