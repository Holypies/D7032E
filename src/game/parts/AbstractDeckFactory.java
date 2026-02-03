package game.parts;

import java.util.Stack;

public interface AbstractDeckFactory {
    Deck createDeck(Stack<Card> cards);
}

