package model.buildingscounter;

import model.buildings.BuildingName;

/**
 * This interface is used to maintain the number of buildings of each type.
 */
public interface BuildingsCounter {
    /**
     * Method used to increase by one the quantity of one type of building.
     * @param name
     *          the name of the building
     */
    void addBuilding(BuildingName name);

    /**
     * Method used to decrease by one the quantity of one type of building.
     * @param name
     *          the name of the building
     */
    void removeBuilding(BuildingName name);

    /**
     * Method used to get the number of building of one type.
     * @param name
     *          the name of the building
     * @return
     *          the number of building of a type present in the map
     */
    int getNumberOf(BuildingName name);
}
