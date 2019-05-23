package model.buildings;

import javafx.util.Pair;

/**
 * Buildings are the primary components of the game. They are the core of the
 * city that the player will create. This is only an high level representation
 * of the buildings only with primary features.
 */
public class Building implements Component {
    private final BuildingName name;
    private final int constructionCost;
    private final Pair<Integer, Integer> dimension;
    private String sprite;
    private Status status;

    /**
     * Constructor for Building used only for create Street because specific types
     * are implemented in other classes.
     * 
     * @param name      of the Building.
     * @param cost      for build the Component.
     * @param dimension X length and Y length of the Building.
     * @param sprite    is a relative path to reference an image.
     * @param status    indicate if the Building is available to be built
     */
    public Building(final BuildingName name, final int cost, final Pair<Integer, Integer> dimension, final String sprite,
            final Status status) {
        if (cost == 0 || sprite.isEmpty()) {
            throw new IllegalArgumentException("These Argument MUST NOT BE NULL or EMPTY");
        }
        this.name = name;
        this.constructionCost = cost;
        this.dimension = dimension;
        this.sprite = sprite;
        this.status = status;
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#getName()
     */
    @Override
    public String getName() {
        return this.name.toString();
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#getCost()
     */
    @Override
    public int getCost() {
        return this.constructionCost;
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#getSprite()
     */
    @Override
    public String getSprite() {
        return this.sprite;
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#setSprite()
     */
    @Override
    public void setSprite(final String newSprite) {
        this.sprite = newSprite;
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#isUnlocked()
     */
    @Override
    public Status isUnlocked() {
        return this.status;
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#setStatus()
     */
    @Override
    public void setStatus() {
        if (this.status == Status.LOCKED) {
            this.status = Status.UNLOCKED;
        } else {
            this.status = Status.LOCKED;
        }
    }

    /*
     * (non-Javadoc)
     * 
     * @see model.building.Component#getDimension()
     */
    @Override
    public Pair<Integer, Integer> getDimension() {
        return this.dimension;
    }

}
