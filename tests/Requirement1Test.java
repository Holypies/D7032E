package tests;

import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;

import java.util.Stack;

import org.junit.Test;

import game.parts.AbstractCardFactory;
import game.parts.AbstractDeckFactory;
import game.parts.DeckLoader;
import game.parts.FileDeckLoader;
import game.parts.GreenAppleDeckFactory;
import game.parts.GreenAppleFactory;
import game.parts.Card;
import game.parts.Deck;

public class Requirement1Test {

    @Test
    public void testGreenDeck(){
        // load cards
        DeckLoader deckLoader = new FileDeckLoader();
        AbstractCardFactory greenFactory = new GreenAppleFactory();
        Stack<Card> greenCards = deckLoader.loadCards("text_files/greenApples.txt", greenFactory);

        // Create Deck
        AbstractDeckFactory gDeckFactory = new GreenAppleDeckFactory();
        Deck deck = gDeckFactory.createDeck(greenCards);


        // Test: draw all cards and see if they match
        boolean test1 = true;
        while (greenCards.isEmpty()) {
            Card card = greenCards.peek();
            Card card2 = deck.drawCard();            
            if (card != card2){
                test1=false;
            }
        }
        assertTrue(test1);

        // Test: deck type
        assertSame(deck.getType(), "GreenApples");
    }
    

    public void main(String[] args) {
        testGreenDeck();
    }
}
