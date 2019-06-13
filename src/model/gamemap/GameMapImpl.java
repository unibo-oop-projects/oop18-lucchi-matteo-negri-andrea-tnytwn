package model.gamemap;

import javafx.util.Pair;
import java.util.Map;
import java.util.HashMap;

import model.buildings.Building;

/**
 * The map is the object in which game buildings are inserted/deleted.
 */
public class GameMapImpl implements GameMap {

    private final Map<Pair<Integer, Integer>, Building> planGame;       //The map of the game.
    private static final Pair<Integer, Integer> ONE_X_ONE_DIMENSION_XY = new Pair<Integer, Integer>(1, 1);        //Dimension building 1x1.
    private static final Pair<Integer, Integer> THREE_X_THREE_DIMENSION_XY = new Pair<Integer, Integer>(3, 3);    //Dimension building 3x3.
    private static final Pair<Integer, Integer> FIVE_X_FIVE_DIMENSION_XY = new Pair<Integer, Integer>(5, 5);      //Dimension building 5x5.

    /**
     * Constructor for create GameMap.
     */
    public GameMapImpl() {
        this.planGame = new HashMap<Pair<Integer, Integer>, Building>();
    }

    /**
     * Getter for obtain the map of the game.
     * @return  the grid of the map.
     */
    public Map<Pair<Integer, Integer>, Building> getGrid() {
        return this.planGame;
    }

    /**
     * Getter for obtain the coordinates of a specific building.
     * @param edifice   the building from which we want to get the coordinates.
     * 
     * @return  the coordinate of the building.
     */
    public Pair<Integer, Integer> getCoordinate(final Building edifice) {

        Pair<Integer, Integer> coordinateB = new Pair<Integer, Integer>(0, 0);
        int coordinateY = 0;
        int coordinateX = 0;
        for (/*final*/ Map.Entry<Pair<Integer, Integer>, Building> entry: this.planGame.entrySet()) {
            if (entry.getValue() == edifice) {
                if (edifice.getDimension().equals(ONE_X_ONE_DIMENSION_XY)) {
                    coordinateB = entry.getKey();
                    break;
                } else if (edifice.getDimension().equals(THREE_X_THREE_DIMENSION_XY)) {
                    coordinateY = entry.getKey().getKey() + 1;
                    coordinateX = entry.getKey().getValue() + 1;
                    coordinateB = new Pair<Integer, Integer>(coordinateY, coordinateX);
                    break;
                } else if (edifice.getDimension().equals(FIVE_X_FIVE_DIMENSION_XY)) {
                    coordinateY = entry.getKey().getKey() + 2;
                    coordinateX = entry.getKey().getValue() + 2;
                    coordinateB = new Pair<Integer, Integer>(coordinateY, coordinateX);
                    break;
                }
            }
        }
        return coordinateB;
    }

    /**
     * Method for add a building in the map of the game.
     * @param edifice   the building to be inserted in the map. 
     * 
     * @param coordinateY       coordinate y of the grid.
     * 
     * @param coordinateX       coordinate x of the grid.
     * 
     */
    public void addBuilding(final Building edifice, final int coordinateY, final int coordinateX) {

        final boolean control = controlExistBuilding(edifice, coordinateY, coordinateX);
        if (control) {
            if (edifice.getDimension().equals(ONE_X_ONE_DIMENSION_XY)) {
                this.planGame.put(new Pair<Integer, Integer>(coordinateY, coordinateX), edifice);
            }
            if (edifice.getDimension().equals(THREE_X_THREE_DIMENSION_XY)) {
                for (int y = coordinateY - 1; y <= coordinateY + 1; y++) {
                    for (int x = coordinateX - 1; x <= coordinateX + 1; x++) {
                        this.planGame.put(new Pair<Integer, Integer>(y, x), edifice);
                    }
                }
            }
            if (edifice.getDimension().equals(FIVE_X_FIVE_DIMENSION_XY)) {
                for (int y = coordinateY - 2; y <= coordinateY + 2; y++) {
                    for (int x = coordinateX - 2; x <= coordinateX + 2; x++) {
                        this.planGame.put(new Pair<Integer, Integer>(y, x), edifice);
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
     * 
     * @param coordinateY       coordinate y of the grid.
     * 
     * @param coordinateX       coordinate x of the grid.
     */
    public void deleteBuilding(final Building edifice, final int coordinateY, final int coordinateX)  {

        if (edifice.getDimension().equals(ONE_X_ONE_DIMENSION_XY)) {
            this.planGame.remove(new Pair<Integer, Integer>(coordinateY, coordinateX));
        } else if (edifice.getDimension().equals(THREE_X_THREE_DIMENSION_XY)) {
            for (int y = coordinateY - 1; y <= coordinateY + 1; y++) {
                for (int x = coordinateX - 1; x <= coordinateX + 1; x++) {
                    this.planGame.remove(new Pair<Integer, Integer>(y, x));
                }
            }
        } else if (edifice.getDimension().equals(FIVE_X_FIVE_DIMENSION_XY)) {
            for (int y = coordinateY - 2; y <= coordinateY + 2; y++) {
                for (int x = coordinateX - 2; x <= coordinateX + 2; x++) {
                    this.planGame.remove(new Pair<Integer, Integer>(y, x));
                }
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
    private boolean controlExistBuilding(final Building edifice, final int coordinateY, final int coordinateX) {

        boolean control = true;
        if (edifice.getDimension().equals(ONE_X_ONE_DIMENSION_XY)
                && this.planGame.get(new Pair<Integer, Integer>(coordinateY, coordinateX)) != null) {   //if if the building is 1x1
                control = false;
        } else if (edifice.getDimension().equals(THREE_X_THREE_DIMENSION_XY)) {   //if if the building is 3x3
          //Control every single square of the 3x3 square
            for (int y = coordinateY - 1; y <= coordinateY + 1; y++) {
                for (int x = coordinateX - 1; x <= coordinateX + 1; x++) {
                    if (this.planGame.get(new Pair<Integer, Integer>(y, x)) != null) {
                        control = false;
                    }
                }
            }
        } else if (edifice.getDimension().equals(FIVE_X_FIVE_DIMENSION_XY)) {   //if if the building is 5x5
          //Control every single square of the 5x5 square
            for (int y = coordinateY - 2; y <= coordinateY + 2; y++) {
                for (int x = coordinateX - 2; x <= coordinateX + 2; x++) {
                    if (this.planGame.get(new Pair<Integer, Integer>(y, x)) != null) {
                        control = false;
                    }
                }
            }
        }
        return control;
    }
}
