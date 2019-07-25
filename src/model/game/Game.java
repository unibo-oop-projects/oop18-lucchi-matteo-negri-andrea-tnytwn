/**
 * 
 */
package model.game;
import java.util.List;

import javafx.util.Pair;
import model.buildings.Building;
import model.buildings.Residential;
import model.gamemap.GameMap;
import model.resources.Resource;
import model.welfare.Welfare;

/**
 * This interface models the main actor of the game.
 */
public interface Game {
    /**
     * This method returns the current GameMap.
     * @return GameMap
     *          The game map.
     */
    GameMap getMap();
    /**
     * This method returns the total amount of all type of resources.
     * @return Resource
     *          the resources.
     */
    List<Resource> getResources();
    /**
     * This method creates a new Building on the Map.
     * @param build
     *          The Building to be constructed.
     * @param position
     *          Where build is going to be constructed.
     */
    void createBuilding(Building build, Pair<Integer, Integer> position);
    /**
     * This method demolish an existing Building.
     * @param build
     *          The building to be demolished.
     */
    void demolishBuilding(Building build);
    /**
     * This method shown the Welfare status of a Residential Building.
     * @param res
     *          The Residential building.
     * @return Welfare
     *          The current status of welfare of this residential building.
     */
    Welfare getBuildingWelfare(Residential res);
    /**
     * This method return the current status of the city Welfare.
     * @return Welfare
     *          The city current Welfare.
     */
    Welfare getCityWelfare();
    /**
     * This method returns the only instance of game, because the Singleton pattern is adopted.
     * @return Game
     *          The Singleton instance of Game.
     */
    Game getGame();
    /**
     * @return the daily money income of the city.
     */
    int getMoneyIncome();
    /**
     * @return the daily money cost of the city.
     */
    int getMoneyCost();
    /**
     * @return the daily water income of the city
     */
    int getWaterIncome();
    /**
     * @return the daily water cost of the city
     */
    int getWaterCost();
    /**
     * @return the daily energy income of the city
     */
    int getEnergyIncome();
    /**
     * @return the daily energy cost of the city
     */
    int getEnergyCost();
}
