package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class DiscardPlayedApples implements Command{
    private final PlayService game;

    public DiscardPlayedApples(PlayService game){
        this.game = game;
    }

    @Override
    public void execute(PlayStateMachine sm) {
        game.discardPlayedApples();
        sm.processEvent(Event.APPLES_DISCARDED);
    }
}
