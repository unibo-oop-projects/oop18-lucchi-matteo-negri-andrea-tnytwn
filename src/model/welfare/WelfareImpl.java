package model.welfare;

import java.util.ArrayList;

/**
 *Welfare is an object contained in buildings.
 *It's a concept that explain the grade of liveability of a building.
 */
public class WelfareImpl implements Welfare {
    private ArrayList<WelfareParameter> welfareParams;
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
        welfareParams = new ArrayList<WelfareParameter>();
        welfareParams.add(WelfareParameter.WATER_COVERAGE);
        welfareParams.add(WelfareParameter.ELECTRIC_COVERAGE);
        welfareParams.add(WelfareParameter.POLLUTION);
        welfareParams.add(WelfareParameter.CONSUMERISM);
        welfareParams.add(WelfareParameter.GARBAGE_COLLECTION);
        welfareParams.add(WelfareParameter.CLEAN_AIR);
        welfareParams.add(WelfareParameter.ZERO_RISK);
        welfareParams.add(WelfareParameter.SAFE_STREETS);
        welfareParams.add(WelfareParameter.HEALTHCARE);
        welfareParams.add(WelfareParameter.BREAD_AND_CIRCUSES);
    }
    /**
     * @return if the building is livable
     * */
    public boolean livable() {
        WelfareParameter waterCoverage = welfareParams.get(welfareParams.indexOf(WelfareParameter.WATER_COVERAGE));
        WelfareParameter electricCoverage = welfareParams.get(welfareParams.indexOf(WelfareParameter.ELECTRIC_COVERAGE));
        WelfareParameter isPolluted = welfareParams.get(welfareParams.indexOf(WelfareParameter.POLLUTION));
        return waterCoverage.isStatus() && electricCoverage.isStatus() && !isPolluted.isStatus();
    }

    /**
     * return the grade of liveability.
     * @return the status of welfare of building
     * */
    public WelfareStatus getStatus() {
        int status = 0;
        WelfareParameter consumerism = welfareParams.get(welfareParams.indexOf(WelfareParameter.CONSUMERISM));
        WelfareParameter garbageCollection = welfareParams.get(welfareParams.indexOf(WelfareParameter.GARBAGE_COLLECTION));
        WelfareParameter cleanAir = welfareParams.get(welfareParams.indexOf(WelfareParameter.CLEAN_AIR));
        WelfareParameter zeroRisk = welfareParams.get(welfareParams.indexOf(WelfareParameter.ZERO_RISK));
        WelfareParameter safeStreet = welfareParams.get(welfareParams.indexOf(WelfareParameter.SAFE_STREETS));
        WelfareParameter healtcare = welfareParams.get(welfareParams.indexOf(WelfareParameter.HEALTHCARE));
        WelfareParameter breadAndCircuses = welfareParams.get(welfareParams.indexOf(WelfareParameter.BREAD_AND_CIRCUSES));
        status = consumerism.isStatus() ? status + 1 : status;
        status = garbageCollection.isStatus() ? status + 1 : status;
        status = cleanAir.isStatus() ? status + 1 : status;
        status = zeroRisk.isStatus() ? status + 1 : status;
        status = safeStreet.isStatus() ? status + 1 : status;
        status = healtcare.isStatus() ? status + 1 : status;
        status = breadAndCircuses.isStatus() ? status + 1 : status;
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
    /**
     * Set a parameter of welfare to a status.
     * @param parameter 
     * Parameter to change status.
     * @param status
     * Status to set.
     * */
    public void setParameter(final WelfareParameter parameter, final boolean status) {
        WelfareParameter param = welfareParams.get(welfareParams.indexOf(parameter));
        param.setState(status);
    }

}
