package tests;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;
import java.util.Stack;

import org.junit.Test;

import game.PlayService;
import game.PlayService.PlayedCard;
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
import networking.ServerService;
public class Requirement12Test {
    @Test
    public void testDrawNewApples(){
        ServerService server = new ServerService();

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
        PlayerMediator playerMediator = new PlayerMediator(4);
        PlayService playService = new PlayService(server, deckMediator, playerMediator, 0);
        
        server.stopAcceptingAndFillBots(4);

        playService.dealNewRedApples();
        
        boolean test = true;
        for(int i = 0; i<playerMediator.getPlayers().size();i++){
            int size = playerMediator.getPlayerHand(i).size();
            if(size !=7){
                test = false;
                break;
            }
        }
        assertTrue(test);
    }
}
