package model.welfare;

/**
 * This enumerator contains the list of parameters.
 */
public enum WelfareParameter {
    /**
     * Indicates if the building has access to water.
     */
    WATER_COVERAGE(false),
    /**
     * Indicates if the building has access to electric current.
     */
    ELECTRIC_COVERAGE(false),
    /**
     * Indicates if the building is  polluted.
     */
    POLLUTION(false),
    /**
     * Indicates if there's a supermarket near the building.
     */
    CONSUMERISM(false),
    /**
     * Indicates if thrash is collected, which is possible by having a dump.
     */
    GARBAGE_COLLECTION(false),
    /**
     * Indicates if there's a Park near the building.
     */
    CLEAN_AIR(false),
    /**
     * Indicates if a FireStation is near the building.
     */
    ZERO_RISK(false),
    /**
     * Indicates if a PoliceStation is near the building.
     */
    SAFE_STREETS(false),
    /**
     * Indicates if there's an Hospital in the city.
     */
    HEALTHCARE(false),
    /**
     * Indicates if there are Casinos or Stadiums in the city.
     */
    BREAD_AND_CIRCUSES(false);

    /**
     * Indicates the state of the parameter.
     */
    private boolean state;

    /**
     * Default Constructor.
     * @param state
     * The initial state of the parameter.
     */
    WelfareParameter(final boolean state) {
        this.setState(state);
    }

    /**
     * @return the state.
     */
    public boolean isStatus() {
        return state;
    }

    /**
     * @param state
     * the state to set.
     */
    public void setState(final boolean state) {
        if (this.state != state) {
            this.state = state;
        } else {
            return;
        }
    }
}
