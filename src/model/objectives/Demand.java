package model.objectives;

import java.util.List;
import java.util.Map;

import model.buildings.Building;
import model.resources.ResourceType;

/**
 * Interface used to specify the items required to unlock an objective/achievements.
 */
public interface Demand {

    /**
     * @return a Map with the required resources
     */
    Map<ResourceType, Integer> getResources();

    /**
     * @return a Map with the required buildings
     */
    Map<List<Building>, Integer> getBuildings();
}
