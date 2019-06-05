package model.buildings;

import javafx.util.Pair;

/**
 * Class used for represent Commercial Buildings and its features.
 */
public class Commercial extends Building {
    private final int energyUse;
    private final int income;

    /**
     * Constructor for create Commercial objects.
     * 
     * @param name      of Building.
     * @param cost      for build object.
     * @param dimension of the Building.
     * @param sprite    is a relative path to reference an image.
     * @param status    indicate if the Building is available to be built.
     * @param energyUse is the q.ty of energy used by the Building.
     * @param income    is the q.ty of money produced by the Commercial Building.
     */
    public Commercial(final BuildingName name, final int cost, final Pair<Integer, Integer> dimension,
            final String sprite, final Status status, final int energyUse, final int income) {
        super(name, cost, dimension, sprite, status);
        if (energyUse == 0 || income == 0) {
            throw new IllegalArgumentException("These Argument MUST NOT BE NULL or EMPTY");
        }
        this.energyUse = energyUse;
        this.income = income;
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
     * Getter for obtain the money produced by the Building.
     * 
     * @return the money produced.
     */
    public int getIncome() {
        return this.income;
    }
}
