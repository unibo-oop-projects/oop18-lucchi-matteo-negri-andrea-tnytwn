package utility;

import javafx.util.Pair;

/**
 * 
 */
public final class PositionControllerHelper {

    private static Pair<Integer, Integer> position;

    private PositionControllerHelper() {
    }

    /**
     * 
     * @param pos
     *          the position of last building built
     */
    public static void setPosition(final Pair<Integer, Integer> pos) {
        position = pos;
    }

    /**
     * 
     */
    public static void setDefault() {
        position = new Pair<Integer, Integer>(-1, -1);
    }

    /**
     * 
     * @return
     *          the position of last building buil
     */
    public static Pair<Integer, Integer> getPosition() {
        return position;
    }

    /**
     * 
     * @return
     *          true:   if the position is valid (row and column in their range)
     *          false:  if the position is not valid (the user had close the PositionBuilding window and then there isn't a valid position where build the new building
     */
    public static boolean isValidPosition() {
        return position.getKey() != -1;
    }
}
