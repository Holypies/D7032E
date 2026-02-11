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
import networking.ServerService;
public class Requirement13Test {
    @Test
    public void testNewJudge(){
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
        int totalPlayers = 4;
        DeckMediator deckMediator = new DeckMediator(greenDeck, redDeck);
        PlayerMediator playerMediator = new PlayerMediator(totalPlayers);
        PlayService playService = new PlayService(server, deckMediator, playerMediator, 0);

        int judge1 = playerMediator.getJudge().getId();
        playService.selectNextJudge();
        assertEquals(judge1+1 % totalPlayers, playerMediator.getJudge().getId());


    }   
}
