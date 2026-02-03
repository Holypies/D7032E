package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class DrawGreenApple implements Command {
    private final PlayService game;
    public DrawGreenApple(PlayService game){
        this.game = game;
    }

    @Override
    public void execute(PlayStateMachine sm) {
        game.drawGreenApple();
        sm.processEvent(Event.GREENAPPLE_DRAWN);
    }
}
