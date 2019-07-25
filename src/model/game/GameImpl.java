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
import model.resources.ResourceImpl;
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
     * The only instance of Singleton GameImpl.
     */
    private static GameImpl instance;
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
    /**
     * The daily money income.
     */
    private int moneyIncome;
    /**
     * The daily money cost.
     */
    private int moneyCost;
    /**
     * The daily water income.
     */
    private int waterIncome;
    /**
     * The daily water cost.
     */
    private int waterCost;
    /**
     * The daily energy income.
     */
    private int energyIncome;
    /**
     * The daily energy cost.
     */
    private int energyCost;

    /*private final Objective achievements;*/

    /**
     * The constructor used just at first use.
     */
    private GameImpl() {
        /* Maybe we should add String description on the ResourceType enum*/
        /*ML: "There is one already"*/
        this.money = new ResourceImpl(ResourceType.MONEY, 0);
        this.water = new ResourceImpl(ResourceType.WATER, 0);
        this.energy = new ResourceImpl(ResourceType.ENERGY, 0);
        this.population = new ResourceImpl(ResourceType.PEOPLE, 0);
        this.map = new GameMapImpl();
        this.cityWelfare = new WelfareImpl();
        this.time = new Timer();
        this.moneyIncome = 0;
        this.moneyCost = 0;
        this.waterIncome = 0;
        this.waterCost = 0;
        this.energyIncome = 0;
        this.energyCost = 0;
    }
    /**
     * At first use creates Game Singleton.
     * @return Game
     *          the Game Singleton.
     */
    public static GameImpl getGameImpl() {
        synchronized (GameImpl.class) {
            if (instance == null) {
                instance = new GameImpl();
            }
        }
        return instance; 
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
        /*ML: Must consult Andrea Scarpellini first.*/
        this.map.addBuilding(build, position.getKey(), position.getValue());
        //ML: "Must add changes to the daily incomes and costs"
    }

    @Override
    public void demolishBuilding(final Building build) {
        this.map.deleteBuilding(build, this.map.getCoordinate(build).getKey(), this.map.getCoordinate(build).getKey());
        //ML: "Must add changes to the daily incomes and costs"
    }

    @Override
    public Welfare getBuildingWelfare(final Residential res) {
        /*Must consult Andrea Scarpellini and Enrico Collina first.*/
        //AS: "OK, I understood what I have to do but where I have to put the values?"
        /*ML: "it isn't decided yet"*/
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
    /**
     * @return the money income
     */
    public int getMoneyIncome() {
        return this.moneyIncome;
    }
    /**
     * @return the money cost
     */
    public int getMoneyCost() {
        return this.moneyCost;
    }
    /**
     * @return the water income
     */
    public int getWaterIncome() {
        return this.waterIncome;
    }
    /**
     * @return the water cost
     */
    public int getWaterCost() {
        return this.waterCost;
    }
    /**
     * @return the energy income
     */
    public int getEnergyIncome() {
        return this.energyIncome;
    }
    /**
     * @return the energy cost
     */
    public int getEnergyCost() {
        return this.energyCost;
    }
    /**
     * @return the only game instance.
     */
    @Override
    public Game getGame() {
        return getGameImpl();
    } 
}
