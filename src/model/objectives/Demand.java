package model.objectives;

import java.util.Map;
import java.util.Optional;

import model.buildings.BuildingName;
import model.resources.ResourceType;

/**
 * This interface is used to specify the items required to unlock an objective/achievements.
 */
public interface Demand {

    /**
     * The method return the list of the required resources to unlock an objective/achievements.
     * 
     * @return
     *          a Map with the required resources
     */
    Optional<Map<ResourceType, Integer>> getResources();

    /**
     * The method return the list of the required buildings to unlock an objective/achievements.
     * 
     * @return
     *          a Map with the required buildings
     */
    Optional<Map<BuildingName, Integer>> getBuildings();

    /**
     * The method allows the creation of a Demand for an objective/achievement that require only resources to be unlocked.
     * 
     * @param resources 
     *          the required resources for the objective/achievement
     * @return
     *          the Demand object
     */
    Demand createDemandOfResources(Map<ResourceType, Integer> resources);

    /**
     * The method allows the creation of a Demand for an objective/achievement that require only buildings to be unlocked.
     * 
     * @param buildings
     *          the required buildings for the objective/achievement
     * @return
     *          the Demand object
     */
    Demand createDemandOfBuildings(Map<BuildingName, Integer> buildings);

    /**
     * The method allows the creation of a Demand for an objective/achievement that require both resources and buildings to be unlocked.
     * 
     * @param resources
     *          the required resources for the objective/achievement
     * @param buildings
     *          the required buildings for the objective/achievement
     * @return
     *          the Demand object
     */
    Demand createCompleteDemand(Map<ResourceType, Integer> resources, Map<BuildingName, Integer> buildings);
}
