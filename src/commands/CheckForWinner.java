package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;


public class CheckForWinner implements Command{
    private final PlayService game;
    public CheckForWinner(PlayService game){
        this.game = game;
    }
    @Override
    public void execute(PlayStateMachine sm) {
        game.checkForWinner();
        if (game.getHasWinner() == true) {
            sm.processEvent(Event.HAS_WINNER);
        }
        sm.processEvent(Event.NO_WINNER);
        
    }
}
