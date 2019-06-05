package model.buildings;

import javafx.util.Pair;

/**
 * Class used for represent Industrial Buildings and its features.
 */
public class Industrial extends Building {
    private final int energyUse;
    private final int workers;
    private final int income;
    private final Pair<Integer, Integer> pollution;

    /**
     * Constructor for create Industrial objects.
     * 
     * @param name      of Building.
     * @param cost      for build object.
     * @param dimension of the Building.
     * @param sprite    is a relative path to reference an image.
     * @param status    indicate if the Building is available to be built.
     * @param energyUse is the q.ty of energy used by the Building.
     * @param workers   is the number of citizens who work in the Industry.
     * @param income    is the q.ty of money produced by the Industry.
     * @param pollution is an area where the wellness will decrease.
     */
    public Industrial(final BuildingName name, final int cost, final Pair<Integer, Integer> dimension,
            final String sprite, final Status status, final int energyUse, final int workers, final int income,
            final Pair<Integer, Integer> pollution) {
        super(name, cost, dimension, sprite, status);
        if (energyUse == 0 || income == 0 || pollution == null) {
            throw new IllegalArgumentException("These Argument MUST NOT BE NULL or EMPTY");
        }
        this.energyUse = energyUse;
        this.workers = workers;
        this.income = income;
        this.pollution = pollution;
    }

    /**
     * Getter for obtain the Energy use of the Building.
     * 
     * @return the energy used.
     */
    public int getEnergyUse() {
        return this.energyUse;
    }

    /**
     * Getter for obtain the number of workers in the Building.
     * 
     * @return the number of workers.
     */
    public int getWorkers() {
        return this.workers;
    }

    /**
     * Getter for obtain the money produced by the Building.
     * 
     * @return the money produced.
     */
    public int getIncome() {
        return this.income;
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
