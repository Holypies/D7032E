package commands;

import game.PlayService;
import game.statemachine.Event;
import game.statemachine.PlayStateMachine;

public class RewardPlayer implements Command{
    private final PlayService game;

    public RewardPlayer(PlayService game){
        this.game = game;
    }
    @Override
    public void execute(PlayStateMachine sm) {
        game.rewardPlayer();
        sm.processEvent(Event.PLAYER_REWARDED);
    }
}

