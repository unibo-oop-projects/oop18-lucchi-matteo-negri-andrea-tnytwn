package model.buildings;

import javafx.util.Pair;

/**
 * Class used for represent Industrial Buildings and its features. This type of
 * building will unlocked only after some achievements reached.
 */
public class Bonus extends Building {
    private final int energyUse;
    private final int waterUse;
    private final int income;
    private final Pair<Integer, Integer> wellness;

    /**
     * Constructor for create Bonus Building objects.
     * 
     * @param name      of Building.
     * @param cost      for build object.
     * @param dimension of the Building.
     * @param sprite    is a relative path to reference an image.
     * @param status    indicate if the Building is available to be built.
     * @param energyUse is the q.ty of energy used by the Building.
     * @param waterUse  is the q.ty of water used by the Building.
     * @param income    is the q.ty of money produced by the Bonus Building.
     * @param wellness  is an area where the wellness will increase.
     */
    public Bonus(final BuildingName name, final int cost, final Pair<Integer, Integer> dimension, final String sprite,
            final Status status, final int energyUse, final int waterUse, final int income,
            final Pair<Integer, Integer> wellness) {
        super(name, cost, dimension, sprite, status);
        if (energyUse == 0 || waterUse == 0 || income == 0 || wellness == null) {
            throw new IllegalArgumentException("These Argument MUST NOT BE NULL or EMPTY");
        }
        this.energyUse = energyUse;
        this.waterUse = waterUse;
        this.income = income;
        this.wellness = wellness;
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
     * Getter for obtain q.ty of water used by the Building.
     * 
     * @return the q.ty of water used by the Building.
     */
    public int getWaterUse() {
        return this.waterUse;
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
     * be increase.
     * 
     * @return the X length and Y length of the area.
     */
    public Pair<Integer, Integer> getWellness() {
        return this.wellness;
    }
}
