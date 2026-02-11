package tests;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Stack;

import org.junit.Test;

import game.parts.AbstractCardFactory;
import game.parts.AbstractDeckFactory;
import game.parts.DeckLoader;
import game.parts.FileDeckLoader;
import game.parts.GreenAppleDeckFactory;
import game.parts.GreenAppleFactory;
import game.parts.RedAppleDeckFactory;
import game.parts.RedAppleFactory;
import game.parts.Card;
import game.parts.Deck;

public class Requirement3Test {
    @Test
    public void TestDeckShuffle(){
        DeckLoader deckLoader = new FileDeckLoader();
        AbstractCardFactory greenFactory = new GreenAppleFactory();
        AbstractCardFactory redFactory = new RedAppleFactory();

        Stack<Card> greenCards = deckLoader.loadCards("text_files/greenApples.txt", greenFactory);
        Stack<Card> redCards = deckLoader.loadCards("text_files/redApples.txt", redFactory);

        AbstractDeckFactory gDeckFactory = new GreenAppleDeckFactory();
        AbstractDeckFactory rDeckFactory = new RedAppleDeckFactory();

        Deck greenDeck = gDeckFactory.createDeck(greenCards);
        Deck redDeck = rDeckFactory.createDeck(redCards);

        // Test red: draw card after shuffle 
        redDeck.shuffleDeck();
        boolean testRed = true;
        Card card = redDeck.drawCard();
        if (card == redCards.pop()){
            testRed=false;
        }
        
        assertTrue(testRed);

        // Test green
        greenDeck.shuffleDeck();
        boolean testGreen = true;
        card = greenDeck.drawCard();
        if (card == redCards.pop()){
                testGreen=false;
        }
        assertTrue(testGreen);
    }
}
