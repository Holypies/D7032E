package tests;

import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Stack;

import org.junit.Test;

import game.parts.AbstractCardFactory;
import game.parts.AbstractDeckFactory;
import game.parts.Card;
import game.parts.Deck;
import game.parts.DeckLoader;
import game.parts.FileDeckLoader;
import game.parts.RedAppleDeckFactory;
import game.parts.RedAppleFactory;

public class Requirement2Test {
    @Test
    public void TestRedDeck(){
        // load cards
        DeckLoader deckLoader = new FileDeckLoader();
        AbstractCardFactory redFactory = new RedAppleFactory();
        Stack<Card> redCards = deckLoader.loadCards("text_files/redApples.txt", redFactory);

        // Create Deck
        AbstractDeckFactory rDeckFactory = new RedAppleDeckFactory();
        Deck deck = rDeckFactory.createDeck(redCards);

        boolean test1 = true;
        // Test: draw all cards and see if they match
        while (redCards.isEmpty()) {
            Card card = redCards.peek();
            Card card2 = deck.drawCard();            
            if (card != card2){
                test1=false;
            }
        }
        assertTrue(test1);

        // Test: deck type
        assertSame(deck.getType(), "RedApples");
    }
}
