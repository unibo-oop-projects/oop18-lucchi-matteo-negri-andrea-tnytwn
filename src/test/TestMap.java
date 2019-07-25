package test;

import model.gamemap.GameMap;
import model.gamemap.GameMapImpl;
import model.buildings.Building;
import model.buildings.Status;
import model.buildings.BuildingName;

import static org.junit.Assert.fail;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import javafx.util.Pair;
/**
 * Test for the class GameMapImpl.
 */
public class TestMap {

    /**
     *  Test the creation of a new Map.
     */
    @Test public void testCreationMapOK() {
        try {
            final GameMap map = new GameMapImpl();
            map.getGrid();
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * Test populate the Map with the Buildings.
     */
    @Test public void testAddBuildingInTheMapOK() {
        try {
            final GameMap map = new GameMapImpl();
            final Building edifice1 = new Building(BuildingName.APPARTAMENTO, 1000, 3, "s", Status.UNLOCKED);
            final Building edifice2 = new Building(BuildingName.APPARTAMENTO, 1000, 3, "s", Status.UNLOCKED);
            map.addBuilding(edifice1, 1, 1);
            map.addBuilding(edifice2, 4, 1);
            assertEquals(map.getCoordinate(edifice1), new Pair<Integer, Integer>(1, 1));
            assertEquals(map.getCoordinate(edifice2), new Pair<Integer, Integer>(4, 1));
            map.getGrid();
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }

    /**
     * Test for elimitate a Building from the Map.
     */
    @Test public void testDeleteBuildingFromTheMapOK() {
        try {
            final GameMap map = new GameMapImpl();
            final Building edifice1 = new Building(BuildingName.APPARTAMENTO, 1000, 3, "s", Status.UNLOCKED);
            final Building edifice2 = new Building(BuildingName.APPARTAMENTO, 1000, 3, "s", Status.UNLOCKED);
            final Building edifice3 = new Building(BuildingName.APPARTAMENTO, 1000, 3, "s", Status.UNLOCKED);
            map.addBuilding(edifice1, 1, 1);
            map.addBuilding(edifice2, 8, 4);
            map.addBuilding(edifice3, 4, 3);
            assertEquals(map.getCoordinate(edifice1), new Pair<Integer, Integer>(1, 1));
            assertEquals(map.getCoordinate(edifice2), new Pair<Integer, Integer>(8, 4));
            assertEquals(map.getCoordinate(edifice3), new Pair<Integer, Integer>(4, 3));
            map.getGrid();
            final Pair<Integer, Integer> coordinate = map.getCoordinate(edifice1);
            map.deleteBuilding(edifice1, coordinate.getKey(), coordinate.getValue());
            map.getGrid();
        } catch (Exception e) {
            fail(e.getMessage());
        }
    }
}
