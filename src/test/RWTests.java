import org.junit.jupiter.api.Test;
import rw.battle.Battle;
import rw.battle.Maximal;
import rw.battle.PredaCon;
import rw.battle.Robot;
import rw.enums.MovementSpeed;
import rw.enums.Role;
import rw.enums.WeaponType;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RWTests {

    /**
     * This test does not count for credit for A2
     */
    @Test
    void gameStringExample() {
        //This test mimics the example battle.txt input
        //Should be good example of common output format to match for your gameString/battleString attempts for A2

        //Since IDs are a static class variable, for each unit test to act like Battle is new and entities are the first we've seen
        //We need to reset the ID counter to 1 so PredaCon is 1 and Maximal is 2
        //If we didn't do this each gameString test our IDs would continue to increase through-out all the tests instead
        //of starting at 1 each time
        Robot.resetIDCounter();
        //Do a regular test
        //Make OO test framework
        PredaCon e1 = new PredaCon('P', "PredaKing", 10, WeaponType.CLAWS, MovementSpeed.FAST);
        Maximal e6 = new Maximal('O', "Optimus Primal", 10, Role.LEADER, 3, 1);
        Battle battle = new Battle(3, 3);
        battle.addEntity(0, 0, e1);
        battle.addEntity(2, 2, e6);
        //Expected is this String
        String expected = """
                #####
                #P..#
                #...#
                #..O#
                #####
                NAME   \tS\tNAME\tH\tSPEED\tSTATE\tINFO
                Pred(1)\tP\tPredaKing\t10\tFAST\tALIVE\tCLAWS
                Maxi(2)\tO\tOptimus Primal\t10\tNORMAL\tALIVE\tLEADER\t5\t3
                """;
        //Get actual from world.gameString()
        String actual = battle.gameString();
        //Now call function
        assertEquals(expected, actual);
    }
    /**
     * This test does not count for credit for A2
     */
    @Test
    void gameStringExampleDuplicate() {
        //Here we remove the ID reset and this test will fail now (uncomment it and it will pass)
        //Robot.resetIDCounter();
        PredaCon e1 = new PredaCon('P', "PredaKing", 10, WeaponType.CLAWS, MovementSpeed.FAST);
        Maximal e6 = new Maximal('O', "Optimus Primal", 10, Role.LEADER, 3, 1);
        Battle battle = new Battle(3, 3);
        battle.addEntity(0, 0, e1);
        battle.addEntity(2, 2, e6);
        String expected = """
                #####
                #P..#
                #...#
                #..O#
                #####
                NAME   \tS\tNAME\tH\tSPEED\tSTATE\tINFO
                Pred(1)\tP\tPredaKing\t10\tFAST\tALIVE\tCLAWS
                Maxi(2)\tO\tOptimus Primal\t10\tNORMAL\tALIVE\tLEADER\t5\t3
                """;
        String actual = battle.gameString();
        assertEquals(expected, actual);
    }

    //TODO: Unit tests for credit (15 marks of 50)

}