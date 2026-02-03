package commands;

import game.statemachine.PlayStateMachine;

public interface Command {
    void execute(PlayStateMachine sm);
}
