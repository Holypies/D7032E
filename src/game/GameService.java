package game;

import game.parts.DeckMediator;
import game.statemachine.GameEvent;
import game.statemachine.GameStateMachine;
import game.statemachine.PlayStateMachine; 
import networking.ServerService;

public class GameService {
    
    // Dependencies
    private final GameStateMachine gameStateMachine;
    private final PlayStateMachine playStateMachine;
    private final DeckMediator deckManager;
    private final PlayerMediator playerMediator;
    private final ServerService serverService;
    private final PlayService playService;
    
    // Configuration
    private final int totalPlayers;
    private int winCondition;

    public GameService(ServerService serverService, DeckMediator deckManager, PlayerMediator playerMediator, int totalPlayers) throws Exception {
        this.serverService = serverService;
        this.deckManager = deckManager;
        this.playerMediator = playerMediator;
        this.totalPlayers = totalPlayers;

        setWinCondition();

        this.playService = new PlayService(serverService, deckManager, playerMediator, winCondition);
        this.playStateMachine = new PlayStateMachine(playService); 
        this.gameStateMachine = new GameStateMachine(this);
        startGame();
    }
    
    public void startGame() {
        gameStateMachine.processEvent(GameEvent.START_GAME);
    }
    
    public void setupGame() throws Exception {
        System.out.println("[GAME SERVICE] Waiting for players...");
        while (serverService.getPlayerCount() < totalPlayers) {
            Thread.sleep(1000); 
        }

        shuffleDecks();
        dealInitialHands();
        
        serverService.broadcast("GAME_STARTING");
        gameStateMachine.processEvent(GameEvent.SETUP_COMPLETE);
    }

    public void playGame() {
        System.out.println("[GAME SERVICE] Handing control to PlayStateMachine.");

        playStateMachine.start(); 

    }


    public void handleGameWinner(Player winner) {
        gameStateMachine.processEvent(GameEvent.HAS_WINNER);
    }

    public void endGame() {
        Player winner = playService.getWinner();
        String winnerMsg = "GAME_OVER::Winner is Player " + winner.getId();
        serverService.broadcast(winnerMsg);
        System.exit(0);
    }


    private void shuffleDecks() {
        deckManager.shuffleGreenDeck();
        deckManager.shuffleRedDeck();
    }
    
    private void dealInitialHands() {
        System.out.println("[GAME SERVICE] Dealing initial hands...");
        for (int i = 0; i < totalPlayers; i++) {
            for (int c = 0; c < 7; c++) {
                playerMediator.drawCardForPlayer(deckManager.drawFromRedDeck(), i);
            }
        }
    }

    private void setWinCondition() throws Exception {
        if (totalPlayers < 3) {
            this.winCondition = 4; 
        } else if (totalPlayers == 4) {
            this.winCondition = 8;
        } else if (totalPlayers == 5) {
            this.winCondition = 7;
        } else if (totalPlayers == 6) {
            this.winCondition = 6;
        } else if (totalPlayers == 7) {
            this.winCondition = 5;
        } else {
            this.winCondition = 4; //8+ players
        }
    }
    public PlayService getPlayService(){
        return this.playService;
    }
    public int getWinCondition(){
        return this.winCondition;
    }
}