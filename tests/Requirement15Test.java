package tests;
import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.Stack;

import org.junit.Test;

import game.GameService;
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
import networking.ResponseCoordinator;
import networking.ServerService;


public class Requirement15Test {
    @Test
    public void testWinner(){
        ArrayList<Boolean> testResult = new ArrayList<>();
        for(int totalPlayers = 4; totalPlayers<9; totalPlayers++){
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
            PlayerMediator playerMediator = new PlayerMediator(totalPlayers);
            int winCondition = 0;
            if (totalPlayers < 3) {
                winCondition = 4; 
            } else if (totalPlayers == 4) {
                winCondition = 8;
            } else if (totalPlayers == 5) {
                winCondition = 7;
            } else if (totalPlayers == 6) {
                winCondition = 6;
            } else if (totalPlayers == 7) {
                winCondition = 5;
            } else {
                winCondition = 4; //8+ players
            }

            try{
              //  GameService GameService = new GameService(server, deckMediator, playerMediator, totalPlayers);
                PlayService playService = new PlayService(server, deckMediator, playerMediator, winCondition);

                server.stopAcceptingAndFillBots(totalPlayers);

                while(!playService.getHasWinner()){
                    playService.dealNewRedApples();
                    playService.chooseRedApples();
                    playService.judgeApples();
                    playService.rewardPlayer();
                    playService.checkForWinner();
                }
                
                boolean test = false;
                if(playService.getWinner().getScore()==winCondition){
                    test = true;
                }
                
                testResult.add(test);
            }catch(Exception e){
                System.out.print(e);
            }   
        }

        boolean test = false;
        for(boolean b : testResult) {
            if(!b){ 
                test=false;
            }else{
                test = true;
            }  
        }
        assertTrue(test);
    }
}
