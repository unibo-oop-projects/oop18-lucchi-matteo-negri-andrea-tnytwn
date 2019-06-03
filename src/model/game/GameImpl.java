/**
 * 
 */
package model.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import javafx.util.Pair;
import model.buildings.Building;
import model.buildings.Residential;
import model.gamemap.GameMap;
import model.gamemap.GameMapImpl;
import model.resources.BottomZeroResource;
import model.resources.BottomlessResource;
import model.resources.Resource;
import model.resources.ResourceType;
import model.welfare.Welfare;
import model.welfare.WelfareImpl;

/**
 * This class implements the interface Game.
 * The Singleton template is used.
 */
public final class GameImpl implements Game {
    /**
     * The current map.
     */
    private final GameMap map;
    /**
     * The wealth of the city.
     */
    private final Resource money;
    /**
     * The amount of water units.
     */
    private final Resource water;
    /**
     * The amount of electric energy units.
     */
    private final Resource energy;
    /**
     * The current number of people living in the city.
     */
    private final Resource population;
    /**
     * The Welfare indicator of the city.
     */
    private final Welfare cityWelfare;
    /**
     * The time passed since the beginning of the game.
     */
    private final Timer time;

    /*private final Objective achievements;*/

    /**
     * Is an inner static class used for initialize a lazy initialization and thread-safe Singleton GAME at first use.
     */
    private static class GameHolder {
        private static final GameImpl GAME = new GameImpl();
    }

    /**
     * The constructor used just at first use.
     */
    private GameImpl() {
        /* Maybe we should add String description on the ResourceType enum*/
        this.money = new BottomlessResource(ResourceType.MONEY, "", 0);
        this.water = new BottomZeroResource(ResourceType.WATER, "", 0);
        this.energy = new BottomZeroResource(ResourceType.ENERGY, "", 0);
        this.population = new BottomZeroResource(ResourceType.PEOPLE, "", 0);
        this.map = new GameMapImpl();
        this.cityWelfare = new WelfareImpl();
        this.time = new Timer();
    }
    /**
     * At first use creates Game Singleton.
     * @return Game
     *          the Game Singleton.
     */
    public static GameImpl getGameImpl() {
        return GameHolder.GAME;
    }

    @Override
    public GameMap getMap() {
        return this.map;
    }

    @Override
    public List<Resource> getResources() {
        final List<Resource> res = new ArrayList<>();
        res.add(this.money);
        res.add(this.water);
        res.add(this.energy);
        res.add(this.population);
        return res;
    }

    @Override
    public void createBuilding(final Building build, final Pair<Integer, Integer> position) {
        /*Must consult Andrea Scarpellini first.*/
    }

    @Override
    public void demolishBuilding(final Building build) {
        /*Must consult Andrea Scarpellini first.*/
    }

    @Override
    public Welfare getBuildingWelfare(final Residential res) {
        /*Must consult Andrea Scarpellini and Enrico Collina first.*/
        return null;
    }

    @Override
    public Welfare getCityWelfare() {
        /*Must consult Enrico Collina.*/
        return this.cityWelfare;
    }
    /**
     * @return the time
     */
    public Timer getTime() {
        return this.time;
    }
}
