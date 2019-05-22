package model.welfare;

import java.util.ArrayList;
import java.util.List;

import javafx.util.Pair;

/**
 * This class handles the Welfare of an individual residential building.
 */
public class IndividualWelfare implements Welfare {
    /**
     * A value used for calculating the total average and the comforts.
     */
    private int level;
    /**
     * Contains all the parameters and their condition (true or false).
     */
    private List<Pair<WelfareParameter, Boolean>> parameters;
    /**
     * Having level higher than 1 changes status.
     */
    private final int averageLimit = 1;
    /**
     * Having level higher than 5 changes status.
     */
    private final int abbundantLimit = 5;

    /**
     * Default Constructor, when created all the values are set to false or zero.
     */
    public IndividualWelfare() {
       this.parameters = new ArrayList<Pair<WelfareParameter, Boolean>>();
       this.level = 0;
    }

    /**
     * Indicates the WelfareStatus of the ResidentialBuilding.
     * @return the current WelfareStatus.
     */
    public WelfareStatus getStatus() {
        if (this.isLivable()) {
            if (this.level > this.averageLimit && this.level <= this.abbundantLimit) {
                return WelfareStatus.ABBUNDANT;
            }
            if (this.level > this.abbundantLimit) {
                return WelfareStatus.EXCELLENT;
            }
            return WelfareStatus.SUFFICIENT;
        } else {
            return WelfareStatus.INSUFFICIENT;
        }
    }

    /**
     * Checks if the ResidentalBuilding is livable.
     * @return true if the ResidentalBuilding is livable
     */
    public boolean isLivable() {
        return (this.waterCoverage && this.electricCoverage && !this.isPolluted);
    }

    /**
     * Checks and updates the current level.
     */
    public void updateLevel() {
        /* MUST USE THE PAIR ENUM*/
        this.level = 0;
    }

}
