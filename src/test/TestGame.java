package test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.util.ArrayList;
import java.util.List;

import org.junit.Test;

import javafx.util.Pair;
import model.building.Building;
import model.building.ConstructionType;
import model.game.GameImpl;

/**
 * This class is used for testing the Game model.
 */
public class TestGame {

    /**
     * Test the creation of a new Gme with the right parameters.
     */
    @Test public void testGameIncomes() {
        try {
            GameImpl.getGameImpl().getDailyIncomes().forEach(x -> assertEquals(x.intValue(), 0));
            GameImpl.getGameImpl().getDailyCosts().forEach(x -> assertEquals(x.intValue(), 0));
            GameImpl.getGameImpl().getResources().forEach(x -> assertEquals(x.getValue().intValue(), 0));
            GameImpl.getGameImpl().getResources().forEach(x -> x.add(1000));
            GameImpl.getGameImpl().getResources().forEach(x -> assertEquals(x.getValue().intValue(), 1000));
            GameImpl.getGameImpl().createBuilding(new Building(ConstructionType.FABBRICA, new Pair<Integer, Integer>(1, 1)), new Pair<Integer, Integer>(1, 1));
            //GameImpl.getGameImpl().getResources().forEach(x -> System.out.println(x.getName() + x.getValue()));
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}
