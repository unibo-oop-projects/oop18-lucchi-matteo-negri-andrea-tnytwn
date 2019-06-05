package model.welfare;

/**
 *Welfare is an object contained in buildings.
 *It's a concept that explain the grade of liveability of a building.
 */
public class WelfareImpl implements Welfare {
    private boolean waterCoverage;
    private boolean electricCoverage;
    private boolean isPolluted;
    private boolean consumerism;
    private boolean garbageCollection;
    private boolean cleanAir;
    private boolean zeroRisk;
    private boolean safeStreet;
    private boolean healtcare;
    private boolean breadAndCircuses;
    /**
     *  max sufficent level.
    */
    public static final int SUFFICENT_LEVEL = 2; 
    /**
     * max abbundant level.
     * */
    public static final int ABBUNDANT_LEVEL = 6;
    /**.
     * Base constructor
     * */
    public WelfareImpl() {
        waterCoverage = false;
        electricCoverage = false;
        isPolluted = false;
        consumerism = false;
        garbageCollection = false;
        cleanAir = false;
        zeroRisk = false;
        safeStreet = false;
        healtcare = false;
        breadAndCircuses = false;
    }
    /**
     * @return if the building is livable
     * */
    public boolean livable() {
        return waterCoverage && electricCoverage && !isPolluted;
    }

    /**
     * return the grade of liveability.
     * @return the status of welfare of building
     * */
    public WelfareStatus getStatus() {
        int status = 0;
        status = consumerism ? status + 1 : status;
        status = garbageCollection ? status + 1 : status;
        status = cleanAir ? status + 1 : status;
        status = zeroRisk ? status + 1 : status;
        status = safeStreet ? status + 1 : status;
        status = healtcare ? status + 1 : status;
        status = breadAndCircuses ? status + 1 : status;
        if (!livable()) {
            return WelfareStatus.INSUFFICIENT;
        }
        if (status < SUFFICENT_LEVEL) {
            return WelfareStatus.SUFFICIENT;
        }
        if (status < ABBUNDANT_LEVEL) {
            return WelfareStatus.ABBUNDANT;
        }
        return WelfareStatus.EXCELLENT;
    }
}
