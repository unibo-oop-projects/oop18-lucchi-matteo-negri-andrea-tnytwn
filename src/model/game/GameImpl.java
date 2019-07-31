package model.game;

import java.util.ArrayList;
import java.util.List;
import java.util.Timer;

import javafx.beans.property.SimpleIntegerProperty;
import javafx.util.Pair;
import model.buildings.Building;
import model.buildings.BuildingName;
import model.buildings.Residential;
import model.buildingscounter.BuildingsCounter;
import model.buildingscounter.BuildingsCounterImpl;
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
    private SimpleIntegerProperty moneyIncome;
    /**
     * The daily money cost.
     */
    private SimpleIntegerProperty moneyCost;
    /**
     * The daily water income.
     */
    private SimpleIntegerProperty waterIncome;
    /**
     * The daily water cost.
     */
    private SimpleIntegerProperty waterCost;
    /**
     * The daily energy income.
     */
    private SimpleIntegerProperty energyIncome;
    /**
     * The daily energy cost.
     */
    private SimpleIntegerProperty energyCost;

    /**
     * The counter is used to maintain the number of every type of building.
     */
    private final BuildingsCounter counter;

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
        this.counter = new BuildingsCounterImpl();
        this.moneyIncome = new SimpleIntegerProperty(0);
        this.moneyCost = new SimpleIntegerProperty(0);
        this.waterIncome = new SimpleIntegerProperty(0);
        this.waterCost = new SimpleIntegerProperty(0);
        this.energyIncome = new SimpleIntegerProperty(0);
        this.energyCost = new SimpleIntegerProperty(0);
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

    /*
     * (non-Javadoc)
     * @see model.game.Game#getMap()
     */
    @Override
    public GameMap getMap() {
        return this.map;
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#getResources()
     */
    @Override
    public List<Resource> getResources() {
        final List<Resource> res = new ArrayList<>();
        res.add(this.money);
        res.add(this.water);
        res.add(this.energy);
        return res;
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#createBuilding(model.buildings.Building, javafx.util.Pair)
     */
    @Override
    public void createBuilding(final Building build, final Pair<Integer, Integer> position) {
        this.map.addBuilding(build, position.getKey(), position.getValue());
        this.counter.addBuilding(BuildingName.valueOf(build.getName()));
        //ML: "Must add changes to the daily incomes and costs"
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#demolishBuilding(model.buildings.Building)
     */
    @Override
    public void demolishBuilding(final Building build) {
        this.map.deleteBuilding(build, this.map.getCoordinate(build).getKey(), this.map.getCoordinate(build).getKey());
        this.counter.removeBuilding(BuildingName.valueOf(build.getName()));
        //ML: "Must add changes to the daily incomes and costs"
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#getBuildingWelfare(model.buildings.Residential)
     */
    @Override
    public Welfare getBuildingWelfare(final Residential res) {
        /*Must consult Andrea Scarpellini and Enrico Collina first.*/
        //AS: "OK, I understood what I have to do but where I have to put the values?"
        /*ML: "it isn't decided yet"*/
        return null;
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#getCityWelfare()
     */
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

    /*
     * (non-Javadoc)
     * @see model.game.Game#getDailyIncomes()
     */
    @Override
    public List<Integer> getDailyIncomes() {
        final List<Integer> inc = new ArrayList<>();
        inc.add(this.moneyIncome.get());
        inc.add(this.waterIncome.get());
        inc.add(this.energyIncome.get());
        return inc;
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#getDailyCosts()
     */
    @Override
    public List<Integer> getDailyCosts() {
        final List<Integer> cos = new ArrayList<>();
        cos.add(this.moneyCost.get());
        cos.add(this.waterCost.get());
        cos.add(this.energyCost.get());
        return cos;
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#getCityPopulation()
     */
    @Override
    public Resource getCityPopulation() {
        return this.population;
    }

    /*
     * (non-Javadoc)
     * @see model.game.Game#getBuildingsCounter()
     */
    @Override
    public BuildingsCounter getBuildingsCounter() {
        return this.counter;
    }
}
