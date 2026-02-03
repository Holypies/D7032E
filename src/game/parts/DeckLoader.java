package game.parts;

import java.util.Stack;

public interface DeckLoader {
    Stack<Card> loadCards(String source, AbstractCardFactory factory);
}
