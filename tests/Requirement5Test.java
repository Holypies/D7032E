package tests;

import static org.junit.jupiter.api.Assertions.assertNotEquals;

import org.junit.Test;

import game.PlayerMediator;


public class Requirement5Test {
    @Test
    public void TestInitialRandomJudge(){
        PlayerMediator playerMediator1 = new PlayerMediator(10);
        PlayerMediator playerMediator2 = new PlayerMediator(10);

        assertNotEquals(playerMediator1.getJudge(), playerMediator2.getJudge());
    }
}
