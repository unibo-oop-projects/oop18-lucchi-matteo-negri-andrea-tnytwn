package model.buildings;

import javafx.util.Pair;

/**
 * Class used for represent Service Buildings and its features.
 */
public class Service extends Building {
    private final int energyUse;
    private final int waterUse;
    private final int workers;
    private final Pair<Integer, Integer> wellness;
    private final Pair<Integer, Integer> pollution;

    /**
     * Constructor for create Service Building objects.
     * 
     * @param name      of Building.
     * @param cost      for build object.
     * @param dimension of the Building.
     * @param sprite    is a relative path to reference an image.
     * @param status    indicate if the Building is available to be built.
     * @param energyUse is the q.ty of energy used by the Building.
     * @param waterUse  is the q.ty of water used by the Building.
     * @param workers   is the number of citizens who work in the Building.
     * @param wellness  is an area where the wellness will increase.
     * @param pollution is an area where the wellness will decrease.
     */
    public Service(final BuildingName name, final int cost, final Pair<Integer, Integer> dimension, final String sprite,
            final Status status, final int energyUse, final int waterUse, final int workers,
            final Pair<Integer, Integer> wellness, final Pair<Integer, Integer> pollution) {
        super(name, cost, dimension, sprite, status);
        if (energyUse == 0 || (waterUse == 0 && name != BuildingName.STAZIONE_POLIZIA)) {
            throw new IllegalArgumentException("These Argument MUST NOT BE NULL or EMPTY");
        }
        this.energyUse = energyUse;
        this.waterUse = waterUse;
        this.workers = workers;
        this.wellness = wellness;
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
     * Getter for obtain q.ty of water used by the Building.
     * 
     * @return the q.ty of water used by the Building.
     */
    public int getWaterUse() {
        return this.waterUse;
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
     * Getter for obtain the dimension of the area where the level of wellness will
     * be increase.
     * 
     * @return the X length and Y length of the area.
     */
    public Pair<Integer, Integer> getWellness() {
        return this.wellness;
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
