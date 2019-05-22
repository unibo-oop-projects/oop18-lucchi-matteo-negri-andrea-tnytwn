package model.welfare;

/**
 *This interface implements a welfare indicator, used for every Residential Building and for the overall city welfare.
 */
public interface Welfare {
    /**
     * This method returns the current status.
     * @return the current status of Welfare
     */
    WelfareStatus getStatus();

    /**
     * This method updates both the level and the status when a parameter changes.
     */
    void updateLevel();
}
