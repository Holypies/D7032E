package tests;
import static org.junit.Assert.assertEquals;

import java.util.Stack;

import org.junit.Test;

import game.PlayService;
import game.PlayerMediator;
import game.parts.AbstractCardFactory;
import game.parts.AbstractDeckFactory;
import game.parts.Card;
import game.parts.Deck;
import game.parts.DeckLoader;
import game.parts.DeckMediator;
import game.parts.FileDeckLoader;
import game.parts.GreenAppleDeckFactory;
import game.parts.GreenAppleFactory;
import game.parts.RedAppleDeckFactory;
import game.parts.RedAppleFactory;
//import networking.ResponseCoordinator;
import networking.ServerService;
public class Requirement11Test {
    @Test
    public void testDiscardPlayedApples(){
        ServerService server = new ServerService();
       // ResponseCoordinator coordinator = new ResponseCoordinator();

        DeckLoader deckLoader = new FileDeckLoader();
        AbstractCardFactory greenFactory = new GreenAppleFactory();
        AbstractCardFactory redFactory = new RedAppleFactory();

        Stack<Card> greenCards = deckLoader.loadCards("text_files/greenApples.txt", greenFactory);
        Stack<Card> redCards = deckLoader.loadCards("text_files/redApples.txt", redFactory);

        AbstractDeckFactory gDeckFactory = new GreenAppleDeckFactory();
        AbstractDeckFactory rDeckFactory = new RedAppleDeckFactory();

        Deck greenDeck = gDeckFactory.createDeck(greenCards);
        Deck redDeck = rDeckFactory.createDeck(redCards);

        DeckMediator deckMediator = new DeckMediator(greenDeck, redDeck);
        PlayerMediator playerMediator = new PlayerMediator(2);
        PlayService playService = new PlayService(server, deckMediator, playerMediator, 0);
        
        server.stopAcceptingAndFillBots(2);
        playService.dealNewRedApples();
        playService.chooseRedApples();
        playService.discardPlayedApples();

        assertEquals(0, playService.getPlayedApples().size());
    }
}
