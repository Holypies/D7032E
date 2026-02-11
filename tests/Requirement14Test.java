package tests;
import static org.junit.Assert.assertTrue;

import java.util.Stack;

import org.junit.Test;

import game.PlayService;
import game.PlayerMediator;
import game.PlayService.PlayedCard;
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
public class Requirement14Test {
    @Test
    public void testScoreKeeping(){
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
        PlayService playService = new PlayService(server, deckMediator, playerMediator, 5);
        

        server.stopAcceptingAndFillBots(totalPlayers);

        playService.dealNewRedApples();
        playService.chooseRedApples();
        playService.judgeApples();
        playService.rewardPlayer();

        boolean test = false;
        for(int i = 0; i<playerMediator.getPlayers().size();i++){
            if(playerMediator.getPlayerScore(i)==1){
                test = true;
            }
        }
        assertTrue(test);
    }
}
