package model.gamemap;

import java.util.List;
import model.buildings.Building;

/**
 * 
 *
 */
public interface GameMap {

    /**
     * Getter for obtain the map of the game.
     * @return the grid of the map
     */
    List<List<Building>> getGrid();

    /**
     * Method for add a building in the map of the game.
     * @param edifice   the building to be inserted in the map
     * 
     * @param coordinateX       coordinate x of the grid
     * 
     * @param coordinateY       coordinate y of the grid
     */
    void addBuilding(Building edifice, int coordinateX, int coordinateY);

    /**
     * Method for delete a building from the map of the game.
     * @param edifice   the building to be insert in the map
     */
    void deleteBuilding(Building edifice);
}
