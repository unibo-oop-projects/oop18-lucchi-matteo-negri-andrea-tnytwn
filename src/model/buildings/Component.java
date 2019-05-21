package model.buildings;

import javafx.util.Pair;

/**
 * Interface used to indicate the generic features of the game buildings.
 */
public interface Component {
    /**
     * Getter for obtain the Component name.
     * 
     * @return the name of the Component.
     */
    String getName();

    /**
     * Getter for obtain the Component construction cost.
     * 
     * @return the building construction cost.
     */
    int getCost();

    /**
     * Getter for obtain Component dimensions.
     * 
     * @return a Pair of two Integer who represent X length and Y length of the
     *         Component.
     */
    Pair<Integer, Integer> getDimension();

    /**
     * Getter for obtain the relative path of the Component sprite.
     * 
     * @return a string who represent the sprite relative path.
     */
    String getSprite();

    /**
     * Setter for the Component sprite, it's used when player power up a Component.
     * 
     * @param newSprite is the Component sprite new path
     */
    void setSprite(String newSprite);

    /**
     * Check if the component is unlocked, in case the player can build it.
     * 
     * @return a Status Object who represent the Component status (locked-unlocked).
     */
    Status isUnlocked();

    /**
     * Setter for change the Component status (locked-unlocked).
     */
    void setStatus();
}
