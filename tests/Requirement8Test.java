package tests;

import static org.junit.Assert.assertFalse;

import java.util.ArrayList;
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
public class Requirement8Test {
    @Test
    public void TestJudgedChoicesRandom(){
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
        playService.chooseRedApples();

        List<PlayedCard> p1 = playService.getPlayedApples(); 
        ArrayList<PlayedCard> list = new ArrayList<>();
        for(PlayedCard card: p1){
            list.add(card);
        }

        playService.printSelectedApples();
        boolean isSame = true;
        for(int i = 0; i<playService.getPlayedApples().size(); i++){
            if(p1.get(i) != list.get(i)){
                isSame=false;
    
            }
        }
        
        assertFalse(isSame);
    }   
}
