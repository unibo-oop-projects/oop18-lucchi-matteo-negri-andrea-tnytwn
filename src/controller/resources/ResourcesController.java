package controller.resources;

import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Pane;
import javafx.scene.layout.BorderPane;

/**
 *
 */
public class ResourcesController {
    private final BorderPane menuResourcesBorder = new BorderPane();

    private final AnchorPane menuResources = new AnchorPane();

    private final Pane menuResourcesTitle = new Pane();

    private final Label menuResourcesLabelTitleMoney = new Label();
    private final Label menuResourcesLabelTitleEnergy = new Label();
    private final Label menuResourcesLabelTitleWater = new Label();
    private final Label menuResourcesLabelTitlePeople = new Label();
    private final Label menuResourcesLabelTitleWelfare = new Label();

    private final Label menuResourcesLabelCurrent = new Label();
    private final Label menuResourcesLabelDailyIncome = new Label();
    private final Label menuResourcesLabelDailyCost = new Label();
    private final Label menuResourcesLabelDailyTotal = new Label();

    private final Pane menuResourcesMidpage = new Pane();

    private final Label menuResourcesLabelMoney = new Label();
    private final Label menuResourcesLabelEnergy = new Label();
    private final Label menuResourcesLabelWater = new Label();

    private final Label menuResourcesLabelMoneyIncome = new Label();
    private final Label menuResourcesLabelEnergyIncome = new Label();
    private final Label menuResourcesLabelWaterIncome = new Label();

    private final Label menuResourcesLabelMoneyCost = new Label();
    private final Label menuResourcesLabelEnergyCost = new Label();
    private final Label menuResourcesLabelWaterCost = new Label();

    private final Label menuResourcesLabelMoneyTotal = new Label();
    private final Label menuResourcesLabelEnergyTotal = new Label();
    private final Label menuResourcesLabelWaterTotal = new Label();

    private final Label menuResourcesLabelPeople = new Label();
    private final Label menuResourcesLabelWelfare = new Label();
}
