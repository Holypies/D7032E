package game.statemachine;

import commands.*;
import game.PlayService;

import java.util.EnumMap;
import java.util.Map;

enum States {
    DRAW_GREENAPPLE,
    CHOOSE_REDAPPLES,
    PRINT_APPLES,
    JUDGE_APPLES,
    REWARD_WINNER,
    DISCARD_PLAYED_APPLES,
    DRAW_RED_APPLES,
    SELECT_NEXT_JUDGE,
    CHECK_FOR_WINNER,
    WINNER,
    ERROR,
}


public class PlayStateMachine {

    private States currentState;
    private final Map<States, Command> stateActions = new EnumMap<>(States.class);
    private Map<States, Map<Event,States>> transitions;
    private final PlayService game;

    public PlayStateMachine(PlayService game){
        this.currentState = States.DRAW_GREENAPPLE;
        this.transitions = new EnumMap<>(States.class);
        this.game = game;

        initStateMachine();
    }

    private void initStateMachine(){

        stateActions.put(States.DRAW_GREENAPPLE, new DrawGreenApple(game));
        stateActions.put(States.CHOOSE_REDAPPLES, new ChooseRedApple(game));
        stateActions.put(States.PRINT_APPLES, new PrintApples(game));
        stateActions.put(States.JUDGE_APPLES, new JudgeApples(game));
        stateActions.put(States.REWARD_WINNER, new RewardPlayer(game));
        stateActions.put(States.CHECK_FOR_WINNER, new CheckForWinner(game));
        stateActions.put(States.DISCARD_PLAYED_APPLES, new DiscardPlayedApples(game));
        stateActions.put(States.DRAW_RED_APPLES, new DrawRedApple(game));
        stateActions.put(States.SELECT_NEXT_JUDGE, new SelectNextJudge(game));
        stateActions.put(States.WINNER, new Winner(game));





        transitions.put(States.DRAW_GREENAPPLE, new EnumMap<>(Event.class));
        transitions.get(States.DRAW_GREENAPPLE).put(Event.GREENAPPLE_DRAWN, States.CHOOSE_REDAPPLES);

        transitions.put(States.CHOOSE_REDAPPLES, new EnumMap<>(Event.class));
        transitions.get(States.CHOOSE_REDAPPLES).put(Event.ALL_REDAPPLES_CHOSEN, States.PRINT_APPLES);

        transitions.put(States.PRINT_APPLES, new EnumMap<>(Event.class));
        transitions.get(States.PRINT_APPLES).put(Event.APPLES_PRINTED, States.JUDGE_APPLES);

        transitions.put(States.JUDGE_APPLES, new EnumMap<>(Event.class));
        transitions.get(States.JUDGE_APPLES).put(Event.APPLES_JUDGED, States.REWARD_WINNER);

        transitions.put(States.REWARD_WINNER, new EnumMap<>(Event.class));
        transitions.get(States.REWARD_WINNER).put(Event.PLAYER_REWARDED, States.CHECK_FOR_WINNER);

        transitions.put(States.CHECK_FOR_WINNER, new EnumMap<>(Event.class));
        transitions.get(States.CHECK_FOR_WINNER).put(Event.NO_WINNER, States.DISCARD_PLAYED_APPLES);
        transitions.get(States.CHECK_FOR_WINNER).put(Event.HAS_WINNER, States.WINNER);

        transitions.put(States.DISCARD_PLAYED_APPLES, new EnumMap<>(Event.class));
        transitions.get(States.DISCARD_PLAYED_APPLES).put(Event.APPLES_DISCARDED, States.SELECT_NEXT_JUDGE);

        transitions.put(States.SELECT_NEXT_JUDGE, new EnumMap<>(Event.class));
        transitions.get(States.SELECT_NEXT_JUDGE).put(Event.NEW_JUDGE_SELECTED, States.DRAW_RED_APPLES);

        transitions.put(States.DRAW_RED_APPLES, new EnumMap<>(Event.class));
        transitions.get(States.DRAW_RED_APPLES).put(Event.NEW_REDAPPLES_DEALT, States.DRAW_GREENAPPLE);

        transitions.put(States.WINNER, new EnumMap<>(Event.class));
        transitions.put(States.ERROR, new EnumMap<>(Event.class));

    }

    public States getCurrentState() {
        return currentState;
    }

    public void processEvent(Event event) {
        handleTransition(event);
    }

    private void handleTransition(Event event) {
        Map<Event, States> stateTransitions = transitions.get(currentState);
        
        if (stateTransitions != null && stateTransitions.containsKey(event)) {
            // Update State
            currentState = stateTransitions.get(event);
            
            // Execute Action
            Command command = stateActions.get(currentState);
            if (command != null) {
                // Pass 'this' so the command can queue the NEXT event
                command.execute(this); 
            }
        } else {
            // Handle error / ignore invalid events
             System.err.println("Invalid transition: " + currentState + " -> " + event);
        }
    }
    public void start() {
        // Explicitly execute the command for the initial state (DRAW_GREENAPPLE)
        Command initialCommand = stateActions.get(currentState);
        if (initialCommand != null) {
            initialCommand.execute(this);
        }
    }
    
}
