package model.welfare;

/**
 *This interface implements a welfare indicator, used for every Residential Building and for the overall city welfare.
 */
public interface Welfare {
    /**
     * This method return if the building can be inhabited.
     * @return true if can be inhabited false if not
     * */
    boolean livable();
    /**
     * This method return the current status of the welfare in a building.
     * @return the current status of Welfare
     */
    WelfareStatus getStatus();
}
