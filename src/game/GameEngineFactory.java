package game;

import game.parts.*;
import java.util.Stack;

public class GameEngineFactory {
    public GameService assemble(int totalPlayers, networking.ServerService server) throws Exception {
        // Data Access Layer
        DeckLoader deckLoader = new FileDeckLoader();
        AbstractCardFactory greenFactory = new GreenAppleFactory();
        AbstractCardFactory redFactory = new RedAppleFactory();

        // Domain Logic
        Stack<Card> greenCards = deckLoader.loadCards("text_files/greenApples.txt", greenFactory);
        Stack<Card> redCards = deckLoader.loadCards("text_files/redApples.txt", redFactory);

        AbstractDeckFactory gDeckFactory = new GreenAppleDeckFactory();
        AbstractDeckFactory rDeckFactory = new RedAppleDeckFactory();
        
        DeckMediator deckMediator = new DeckMediator(
            gDeckFactory.createDeck(greenCards), 
            rDeckFactory.createDeck(redCards)
        );
        PlayerMediator playerMediator = new PlayerMediator(totalPlayers);

        return new GameService(server, deckMediator, playerMediator, totalPlayers);
    }
}
