package model.welfare;

import java.util.ArrayList;
import java.util.stream.Collectors;

/**
 *Welfare is an object contained in buildings.
 *It's a concept that explain the grade of liveability of a building.
 */
public class WelfareImpl implements Welfare {
    private class WelfareParameterStatus {
        private final WelfareParameter type;
        private boolean status;
        WelfareParameterStatus(final WelfareParameter type) {
            this.type = type;
            this.status = false;
        }
        public WelfareParameter getType() {
            return type;
        }
        public boolean isStatus() {
            return status;
        }
        public void setStatus(final boolean status) {
            this.status = status;
        }
    }
    private ArrayList<WelfareParameterStatus> welfareParams;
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
        welfareParams = new ArrayList<WelfareParameterStatus>();
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.WATER_COVERAGE));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.ELECTRIC_COVERAGE));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.POLLUTION));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.CONSUMERISM));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.GARBAGE_COLLECTION));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.CLEAN_AIR));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.ZERO_RISK));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.SAFE_STREETS));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.HEALTHCARE));
        welfareParams.add(new WelfareParameterStatus(WelfareParameter.BREAD_AND_CIRCUSES));
    }
    /**
     * @return if the building is livable
     * */
    public boolean livable() {
        WelfareParameterStatus waterCoverage = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.WATER_COVERAGE)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus electricCoverage = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.ELECTRIC_COVERAGE)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus isPolluted = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.POLLUTION)
                .collect(Collectors.toList()).get(0);

        return waterCoverage.isStatus() && electricCoverage.isStatus() && !isPolluted.isStatus();
    }

    /**
     * return the grade of liveability.
     * @return the status of welfare of building
     * */
    public WelfareStatus getStatus() {
        int status = 0;
        WelfareParameterStatus consumerism = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.WATER_COVERAGE)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus garbageCollection = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.GARBAGE_COLLECTION)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus cleanAir = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.CLEAN_AIR)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus zeroRisk = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.ZERO_RISK)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus safeStreet = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.SAFE_STREETS)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus healtcare = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.HEALTHCARE)
                .collect(Collectors.toList()).get(0);
        WelfareParameterStatus breadAndCircuses = welfareParams.stream()
                .filter(param -> param.getType() == WelfareParameter.BREAD_AND_CIRCUSES)
                .collect(Collectors.toList()).get(0);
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
        WelfareParameterStatus welfareParameter = welfareParams.stream()
                .filter(param -> param.getType() == parameter)
                .collect(Collectors.toList()).get(0);
        welfareParameter.setStatus(status);
    }

}
