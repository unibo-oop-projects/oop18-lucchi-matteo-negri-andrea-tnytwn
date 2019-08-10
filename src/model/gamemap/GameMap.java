package model.gamemap;

import java.util.Map;
import javafx.util.Pair;
import model.building.Construction;

/**
 * Interface used to indicate the methods of the game map class.
 */
public interface GameMap {

    /**
     * Getter for obtain the map of the game.
     * @return the grid of the map.
     */
    Map<Pair<Integer, Integer>, Construction> getGrid();

    /**
     * Getter for obtain the coordinates of a specific building.
     * @param edifice   the building from which we want to get the coordinates.
     * 
     * @return  the coordinate of the building.
     */
    Pair<Integer, Integer> getCoordinate(Construction edifice);

    /**
     * Method for add a building in the map of the game.
     * @param build   the building to be inserted in the map.
     * 
     * @param coordinateX       coordinate x of the grid.
     * 
     * @param coordinateY       coordinate y of the grid.
     */
    void addBuilding(Construction build, int coordinateY, int coordinateX);

    /**
     * Method for delete a building from the map of the game.
     * @param edifice   the building to be insert in the map.
     * 
     * @param coordinateY       coordinate y of the grid.
     * 
     * @param coordinateX       coordinate x of the grid.
     */
    void deleteBuilding(Construction edifice, int coordinateY, int coordinateX);
}
