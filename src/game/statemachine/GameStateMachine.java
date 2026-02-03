package game.statemachine;

import java.util.EnumMap;
import java.util.Map;

import game.GameService;

enum GameStates {
    START,
    SETUP_GAME,
    PLAY_GAME,
    END_GAME,
    ERROR,
}


public class GameStateMachine {
    private GameStates currentState;
    private Map<GameStates, Map<GameEvent,GameStates>> transitions;
    private Map<GameStates, Runnable> stateActions;
    private GameService game;

    public GameStateMachine(GameService game){
        this.transitions = new EnumMap<>(GameStates.class);
        this.stateActions = new EnumMap<>(GameStates.class);
        this.game = game;
        initStateMachine();
        this.currentState = GameStates.START;
        

    }

    private void initStateMachine(){
        transitions.put(GameStates.START, new EnumMap<>(GameEvent.class));
        transitions.get(GameStates.START).put(GameEvent.START_GAME, GameStates.SETUP_GAME);

        transitions.put(GameStates.SETUP_GAME, new EnumMap<>(GameEvent.class));
        transitions.get(GameStates.SETUP_GAME).put(GameEvent.SETUP_COMPLETE, GameStates.PLAY_GAME);
        stateActions.put(GameStates.SETUP_GAME, () -> {
            try {
                game.setupGame();
            } catch (Exception e) {

                e.printStackTrace();
            }
        });


        transitions.put(GameStates.PLAY_GAME, new EnumMap<>(GameEvent.class));
        transitions.get(GameStates.PLAY_GAME).put(GameEvent.HAS_WINNER, GameStates.END_GAME);
        stateActions.put(GameStates.PLAY_GAME, () -> {
            try {
                game.playGame();
            } catch (Exception e) {

                e.printStackTrace();
            }
        });

        transitions.put(GameStates.END_GAME, new EnumMap<>(GameEvent.class));
        stateActions.put(GameStates.END_GAME, () -> {
            try {
                game.endGame();
            } catch (Exception e) {
                e.printStackTrace();
            }
        });

        
        transitions.put(GameStates.ERROR, new EnumMap<>(GameEvent.class));

    }

    public GameStates getCurrentState() {
        return currentState;
    }

   public void processEvent(GameEvent event) {
        Map<GameEvent, GameStates> currentTransitions = transitions.get(currentState);

        if (currentTransitions != null && currentTransitions.containsKey(event)) {
            GameStates newState = currentTransitions.get(event);
            
            System.out.println("Transitioning: " + currentState + " -> " + newState);
            currentState = newState;

            if (stateActions.containsKey(currentState)) {
                stateActions.get(currentState).run();
            }

        } else {
            throw new IllegalStateException("Invalid event: " + event + " for current state: " + currentState);
        }
    }

}
