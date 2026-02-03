package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class ChooseRedApple implements Command{
    private final PlayService game;
    public ChooseRedApple(PlayService game){
        this.game = game;
    }

    @Override
    public void execute(PlayStateMachine sm) {
        game.chooseRedApples();
        sm.processEvent(Event.ALL_REDAPPLES_CHOSEN);
    }
}
