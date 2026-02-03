package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class JudgeApples implements Command {
    private final PlayService game;

    public JudgeApples(PlayService game){
        this.game = game;
    }

    @Override
    public void execute(PlayStateMachine sm) {
        game.judgeApples();
        sm.processEvent(Event.APPLES_JUDGED);
    }
}
