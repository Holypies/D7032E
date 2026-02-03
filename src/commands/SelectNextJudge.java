package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class SelectNextJudge implements Command{
    private PlayService game;
    public SelectNextJudge(PlayService game){
        this.game = game;
    }
    @Override
    public void execute(PlayStateMachine sm) {
        game.selectNextJudge();
        sm.processEvent(Event.NEW_JUDGE_SELECTED);
    }
}
