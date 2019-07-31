package model.objectives;

import java.util.Map;
import java.util.Optional;

import model.buildings.BuildingName;
import model.resources.ResourceType;

/**
 * This class is used to save the resources and/or the buildings required to unlock an objective/achievements.
 */
public class DemandImpl implements Demand {

    private Optional<Map<ResourceType, Integer>> requiredResources = Optional.empty();
    private Optional<Map<BuildingName, Integer>> requiredBuildings = Optional.empty();
    private boolean created;

    /* (non-Javadoc)
     * @see model.objectives.Demand#getResources()
     */
    @Override
    public Optional<Map<ResourceType, Integer>> getResources() {
        return this.requiredResources;
    }

    /* (non-Javadoc)
     * @see model.objectives.Demand#getBuildings()
     */
    @Override
    public Optional<Map<BuildingName, Integer>> getBuildings() {
        return this.requiredBuildings;
    }

    /* (non-Javadoc)
     * @see model.objectives.Demand#createDemandOfResources(java.util.Map)
     */
    @Override
    public  Demand createDemandOfResources(final Map<ResourceType, Integer> resources) {
        if (!checkCreation()) {
            if (resources.isEmpty()) {
                throw new IllegalArgumentException("The number of resources MUST BE at least 1!");
            } else {
                this.requiredResources = Optional.of(resources);
                this.requiredBuildings = Optional.empty();
                this.created = true;
                return this;
            }
        } else {
            throw new IllegalStateException("Cannot override an existing Demand Object.");
        }
    }

    /* (non-Javadoc)
     * @see model.objectives.Demand#createDemandOfBuildings(java.util.Map)
     */
    @Override
    public Demand createDemandOfBuildings(final Map<BuildingName, Integer> buildings) {
        if (!checkCreation()) {
            if (buildings.isEmpty()) {
                throw new IllegalArgumentException("The number of buildings MUST BE at least 1!");
            } else {
                this.requiredResources = Optional.empty();
                this.requiredBuildings = Optional.of(buildings);
                this.created = true;
                return this;
            }
        } else {
            throw new IllegalStateException("Cannot override an existing Demand Object.");
        }
    }

    /* (non-Javadoc)
     * @see model.objectives.Demand#createCompleteDemand(java.util.Map, java.util.Map)
     */
    @Override
    public Demand createCompleteDemand(final Map<ResourceType, Integer> resources, final Map<BuildingName, Integer> buildings) {
        if (!checkCreation()) {
            if (resources.isEmpty() || buildings.isEmpty()) {
                throw new IllegalArgumentException("The number of buildings and resources MUST BE at least 1!");
            } else {
                this.requiredResources = Optional.of(resources);
                this.requiredBuildings = Optional.of(buildings);
                this.created = true;
                return this;
            }
        } else {
            throw new IllegalStateException("Cannot override an existing Demand Object.");
        }
    }

    /**
     * This method checks the status of the demand.
     * 
     * @return
     *          true: if the Demand has already been created previously
     *          false: if the Demand hasn't yet been created
     */
    private boolean checkCreation() {
        return this.created;
    }

}
