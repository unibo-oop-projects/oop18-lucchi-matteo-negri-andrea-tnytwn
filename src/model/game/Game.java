package model.game;
import java.util.List;

import javafx.util.Pair;
import model.achievements.Achievement;
import model.buildings.Building;
import model.buildings.Residential;
import model.buildingscounter.BuildingsCounter;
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
     * This method returns the daily incomes of all type of resources.
     * @return List<Integer>
     *          the daily incomes.
     */
    List<Integer> getDailyIncomes();

    /**
     * This method returns the daily costs of all type of resources.
     * @return List<Integer>
     *          the daily costs.
     */
    List<Integer> getDailyCosts();

    /**
     * This method returns the current population of the city.
     * @return Resource
     *          the current population.
     */
    Resource getCityPopulation();

    /**
     * This method returns how many days have passed in the current Game.
     * @return Integer
     *          how many days have passed in the Game.
     */
    Integer getGameDays();

    /**
     * This method stops time.
     * @return Integer
     *          The time left of the current day.
     */
    Integer stopTime();

    /**
     * This method resumes the Game time from when it stopped.
     * @param timeLeft
     *          The time left for the current day.
     */
    void resumeTime(int timeLeft);

    /**
     * 
     * @return
     *          the Buildings Counter.
     */
    BuildingsCounter getBuildingsCounter();

    /**
     * 
     * @return
     *          the list of all achievements 
     */
    List<Achievement> getAchievements();
}
