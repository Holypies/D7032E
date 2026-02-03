package commands;

import game.PlayService;
import game.statemachine.PlayStateMachine;

public class Winner implements Command{
    private final PlayService game;

    public Winner(PlayService game){
        this.game = game;
    }
    @Override
    public void execute(PlayStateMachine sm) {
        game.hasWinner();
        
    }
}
