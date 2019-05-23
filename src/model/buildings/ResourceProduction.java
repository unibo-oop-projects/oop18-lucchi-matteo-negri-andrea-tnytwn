package model.buildings;

import javafx.util.Pair;

/**
 * Class used for represent Buildings for produce Resources and its features.
 */
public class ResourceProduction extends Building {
    private final int resourceProduced;
    private final ResourceProduced category;
    private final Pair<Integer, Integer> pollution;

    /**
     * Constructor for create objects for produce Resources.
     * 
     * @param name             of Building.
     * @param cost             for build object.
     * @param dimension        of the Building.
     * @param sprite           is a relative path to reference an image.
     * @param status           indicate if the Building is available to be built.
     * @param resourceProduced is the q.ty of resource produced by the Building.
     * @param category         is the type of resource produced.
     * @param pollution        is an area where the wellness will decrease.
     */
    public ResourceProduction(final BuildingName name, final int cost, final Pair<Integer, Integer> dimension,
            final String sprite, final Status status, final int resourceProduced, final ResourceProduced category,
            final Pair<Integer, Integer> pollution) {
        super(name, cost, dimension, sprite, status);
        if (resourceProduced == 0 || pollution == null) {
            throw new IllegalArgumentException("These Argument MUST NOT BE NULL or EMPTY");
        }
        this.resourceProduced = resourceProduced;
        this.category = category;
        this.pollution = pollution;
    }

    /**
     * Getter for obtain the q.ty of resource produced.
     * 
     * @return the resource produced.
     */
    public int getResourceProduced() {
        return this.resourceProduced;
    }

    /**
     * Getter for obtain the the type of resource produced.
     * 
     * @return the resource type.
     */
    public ResourceProduced getCategory() {
        return this.category;
    }

    /**
     * Getter for obtain the dimension of the area where the level of wellness will
     * be decrease.
     * 
     * @return the X length and Y length of the area.
     */
    public Pair<Integer, Integer> getPollution() {
        return this.pollution;
    }
}
