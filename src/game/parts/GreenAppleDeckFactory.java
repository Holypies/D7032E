package game.parts;

import java.util.Stack;

public class GreenAppleDeckFactory implements AbstractDeckFactory {
    @Override
    public Deck createDeck(Stack<Card> cards) {
        return new GreenAppleDeck(cards);
    }
}