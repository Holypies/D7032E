package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class DrawRedApple implements Command{
    private final PlayService game;

    public DrawRedApple(PlayService game){
        this.game = game;
    }
    @Override
    public void execute(PlayStateMachine sm) {
        game.dealNewRedApples();
        sm.processEvent(Event.NEW_REDAPPLES_DEALT);
    }
}
