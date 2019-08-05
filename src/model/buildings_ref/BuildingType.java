package model.buildings_ref;

import javafx.util.Pair;

/**
 *
 */
public enum BuildingType {
    /**
     * 
     */
    APARTMENT("Apartment", -200, 10, -10, -5, 15, null, null),
    /**
     * 
     */
    SUITE("Suite", -660, 30, -30, -15, 40, null, null),
    /**
     * 
     */
    SKYSCRAPER("Skyscraper", -1800, 90, -90, -45, 100, null, null),
    /**
     * 
     */
    FACTORY("Factory", -300, 80, -60, 0, -10, new Pair<Integer, Integer>(9, 9), null),
    /**
     * 
     */
    SHOPPING_CENTER("Shopping Center", -400, 120, -80, 0, 0, null, null),
    /**
     * 
     */
    COAL_POWERPLANT("Coal Fired Power Plant", -1500, 0, 300, 0, 0, new Pair<Integer, Integer>(15, 15), null),
    /**
     * 
     */
    WIND_TURBINE("Wind Turbine Power Plant", -400, 0, 60, 0, 0, null, null),
    /**
     * 
     */
    WATER_TOWER("Water Tower", -500, 0, 0, 50, 0, null, null),
    /**
     * 
     */
    POLICE_STATION("Police Station", -1000, 0, -20, 0, -10, null, new Pair<Integer, Integer>(30, 30)),
    /**
     * 
     */
    FIRERIGHTERS("Firefighters", -1000, 0, -20, -20, -10, null, new Pair<Integer, Integer>(30, 30)),
    /**
     * 
     */
    HOSPITAL("Hospital", -1000, 0, -30, -20, -30, null, new Pair<Integer, Integer>(30, 30)),
    /**
     * 
     */
    PARK("Park", -30, 0, 0, 0, 0, null, new Pair<Integer, Integer>(6, 6)),
    /**
     * 
     */
    RUBBISH_DUMP("Rubbish Dump", -600, 0, -30, -10, 0, new Pair<Integer, Integer>(12, 12), null),
    /**
     * 
     */
    STADIUM("Stadium", -3000, 250, -100, 150, 0, null, null),
    /**
     * 
     */
    CASINO("Casino", -3000, 300, -150, -10, 0, null, null),
    /**
     * 
     */
    STREET("Street", -10, 0, 0, 0, 0, null, null);

    /**
     * 
     */
    private final String type;
    private final Integer cost;
    private final Integer moneyProduction;
    private final Integer energyInfluence;
    private final Integer waterInfluence;
    private final Integer populationHousingCapacity;
    private final Pair<Integer, Integer> pollutionDebufArea;
    private final Pair<Integer, Integer> welfareBonusArea;

    /**
     * 
     * @param type
     * @param cost
     * @param money
     * @param energy
     * @param water
     * @param population
     * @param pollution
     * @param welfare
     */
    BuildingType(final String type, final int cost, final int money, final int energy, final int water, final int population, final Pair<Integer, Integer> pollution, final Pair<Integer, Integer> welfare) {
        this.type = type;
        this.cost = cost;
        this.moneyProduction = money;
        this.energyInfluence = energy;
        this.waterInfluence = water;
        this.populationHousingCapacity = population;
        this.pollutionDebufArea = pollution;
        this.welfareBonusArea = welfare;
    }

    /**
     * 
     * @return String
     *          The formal name of this type of building.
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return the cost
     */
    public Integer getCost() {
        return cost;
    }

    /**
     * @return the moneyProduction
     */
    public Integer getMoneyProduction() {
        return moneyProduction;
    }

    /**
     * @return the energyInfluence
     */
    public Integer getEnergyInfluence() {
        return energyInfluence;
    }

    /**
     * @return the waterInfluence
     */
    public Integer getWaterInfluence() {
        return waterInfluence;
    }

    /**
     * @return the populationHousingCapacity
     */
    public Integer getPopulationHousingCapacity() {
        return populationHousingCapacity;
    }

    /**
     * @return the pollutionDebufArea
     */
    public Pair<Integer, Integer> getPollutionDebufArea() {
        return pollutionDebufArea;
    }

    /**
     * @return the welfareBonusArea
     */
    public Pair<Integer, Integer> getWelfareBonusArea() {
        return welfareBonusArea;
    }
}
