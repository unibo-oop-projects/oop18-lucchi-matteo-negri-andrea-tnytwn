package test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.jupiter.api.Test;

import javafx.util.Pair;
import model.buildings.Building;
import model.buildings.BuildingName;
import model.buildings.Status;
import model.game.Game;
import model.game.GameImpl;

class TestAchievements {

    private Game game;

    @Test
    public void creationGame() {
        game = GameImpl.getGameImpl();
    }

    @Test
    public void unlockServiziPerTutti() {
        game = GameImpl.getGameImpl();
        game.createBuilding(new Building(BuildingName.VIGILI_DEL_FUOCO, 1000, 3, "s", Status.UNLOCKED), new Pair<Integer, Integer>(1, 1));
        assertFalse(game.getAchievements().get(1).isUnlock());
        game.createBuilding(new Building(BuildingName.STAZIONE_POLIZIA, 1000, 3, "s", Status.UNLOCKED), new Pair<Integer, Integer>(4, 4));
        assertFalse(game.getAchievements().get(1).isUnlock());
        game.createBuilding(new Building(BuildingName.OSPEDALE, 1000, 3, "s", Status.UNLOCKED), new Pair<Integer, Integer>(10, 10));
        assertTrue(game.getAchievements().get(1).isUnlock());
        assertFalse(game.getAchievements().get(0).isUnlock());
    }
}
