package model.gamemap;

import javafx.util.Pair;

import java.util.ArrayList;
import java.util.List;
import model.buildings.Building;

/**
 * 
 *
 */
public class GameMapImpl implements GameMap {

    private final List<List<Building>> planGame;       //The map of the game.
    private static final Pair<Integer, Integer> ONE_X_ONE_DIMENSION_XY = new Pair<Integer, Integer>(1, 1);        //Dimension building 1x1.
    private static final Pair<Integer, Integer> THREE_X_THREE_DIMENSION_XY = new Pair<Integer, Integer>(3, 3);    //Dimension building 3x3.
    private static final Pair<Integer, Integer> FIVE_X_FIVE_DIMENSION_XY = new Pair<Integer, Integer>(5, 5);      //Dimension building 5x5.

    /**
     * Constructor for create GameMap.
     */
    public GameMapImpl() {
        this.planGame = new ArrayList<List<Building>>();
        this.planGame.add(new ArrayList<Building>());
    }

    /**
     * Getter for obtain the map of the game.
     * @return  the grid of the map
     */
    public List<List<Building>> getGrid() {
        return this.planGame;
    }

    /**
     * Method for add a building in the map of the game.
     * @param edifice   the building to be inserted in the map 
     * 
     * @param coordinateX       coordinate x of the grid
     * 
     * @param coordinateY       coordinate y of the grid
     * 
     */
    public void addBuilding(final Building edifice, final int coordinateX, final int coordinateY) {

        final boolean control = controlExistBuilding(edifice, coordinateX, coordinateY);
        if (control) {
            if (edifice.getDimension().equals(ONE_X_ONE_DIMENSION_XY)) {
                this.planGame.get(coordinateY).add(coordinateX, edifice);
            }
            if (edifice.getDimension().equals(THREE_X_THREE_DIMENSION_XY)) {
                for (int y = coordinateY - 1; y <= coordinateY + 1; y++) {
                    for (int x = coordinateX - 1; x <= coordinateX + 1; x++) {
                        this.planGame.get(y).add(x, edifice);
                    }
                }
            }
            if (edifice.getDimension().equals(FIVE_X_FIVE_DIMENSION_XY)) {
                for (int y = coordinateY - 2; y <= coordinateY + 2; y++) {
                    for (int x = coordinateX - 2; x <= coordinateX + 2; x++) {
                        this.planGame.get(y).add(x, edifice);
                    }
                }
            }
        } else {
            System.out.println("ERRORE!! L'edificio si sovrappone ad un altro edificio");
        }
    }

    /**
     * Method for delete a building from the map of the game.
     * @param edifice   the building to be delete in the map.
     */
    public void deleteBuilding(final Building edifice)  {

        int indexY = 0;
        int indexX = 0;
        for (int i = 0; i < this.planGame.size(); i++) {
            for (int j = 0; j < this.planGame.get(i).size(); j++) {
                if (this.planGame.get(i).get(j).equals(edifice)) {
                    indexY = i;
                    indexX = j;
                    break;
                }
            }
        }
        for (int y = indexY; y <= y + 2; y++) {
            for (int x = indexX; x <= x + 2; x++) {
                this.planGame.get(y).set(x, null);
            }
        }
    }


    /**
     * Method which checks if building exists in the selected area.
     * @param edifice   the building to be check in the map.
     * 
     * @param coordinateX       coordinate x of the grid.
     * 
     * @param coordinateY       coordinate y of the grid.
     * 
     * @return  the control of the exist building.
     */
    private boolean controlExistBuilding(final Building edifice, final int coordinateX, final int coordinateY) {

        boolean control = true;
        if (edifice.getDimension().equals(ONE_X_ONE_DIMENSION_XY)
                && this.planGame.get(coordinateY).get(coordinateX) != null) {   //if if the building is 1x1
                control = false;
        } else if (edifice.getDimension().equals(THREE_X_THREE_DIMENSION_XY)) {   //if if the building is 3x3
          //Control every single square of the 3x3 square
            for (int y = coordinateY - 1; y <= coordinateY + 1; y++) {
                for (int x = coordinateX - 1; x <= coordinateX + 1; x++) {
                    if (this.planGame.get(y).get(x) != null) {
                        control = false;
                    }
                }
            }
        } else if (edifice.getDimension().equals(FIVE_X_FIVE_DIMENSION_XY)) {   //if if the building is 5x5
          //Control every single square of the 5x5 square
            for (int y = coordinateY - 2; y <= coordinateY + 2; y++) {
                for (int x = coordinateX - 2; x <= coordinateX + 2; x++) {
                    if (this.planGame.get(y).get(x) != null) {
                        control = false;
                    }
                }
            }
        }
        return control;
    }
}
