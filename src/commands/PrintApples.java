package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class PrintApples implements Command{
    private final PlayService game;

    public PrintApples(PlayService game){
        this.game = game;
    }
    @Override
    public void execute(PlayStateMachine sm) {
        game.printSelectedApples();
        sm.processEvent(Event.APPLES_PRINTED);
    }
}
