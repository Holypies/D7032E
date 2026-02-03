package game.parts;

import java.util.Stack;

public class RedAppleDeckFactory implements AbstractDeckFactory {
    @Override
    public Deck createDeck(Stack<Card> cards) {
        return new RedAppleDeck(cards);
    }
}
