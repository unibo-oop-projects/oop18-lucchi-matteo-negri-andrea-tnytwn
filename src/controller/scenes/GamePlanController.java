package controller.scenes;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.building.ConstructionType;
import view.scenecreator.PositionBuilding;
import view.scenecreator.ResourcesMenuLauncher;

/**
*
*/
public class GamePlanController {

    @FXML // fx:id="factory"
    private Button factory; // Value injected by FXMLLoader

    @FXML // fx:id="shoppingCenter"
    private Button shoppingCenter; // Value injected by FXMLLoader

    @FXML // fx:id="achievements"
    private Button achievements; // Value injected by FXMLLoader

    @FXML // fx:id="lowResidential"
    private Button lowResidential; // Value injected by FXMLLoader

    @FXML // fx:id="casino"
    private Button casino; // Value injected by FXMLLoader

    @FXML // fx:id="resources"
    private Button resources; // Value injected by FXMLLoader

    @FXML // fx:id="demolish"
    private Button demolish; // Value injected by FXMLLoader

    @FXML // fx:id="fireFighters"
    private Button fireFighters; // Value injected by FXMLLoader

    @FXML // fx:id="policeStation"
    private Button policeStation; // Value injected by FXMLLoader

    @FXML // fx:id="exit"
    private Button exit; // Value injected by FXMLLoader

    @FXML // fx:id="windTurbine"
    private Button windTurbine; // Value injected by FXMLLoader

    @FXML // fx:id="street"
    private Button street; // Value injected by FXMLLoader

    @FXML // fx:id="powerPlant"
    private Button powerPlant; // Value injected by FXMLLoader

    @FXML // fx:id="waterTower"
    private Button waterTower; // Value injected by FXMLLoader

    @FXML // fx:id="stadium"
    private Button stadium; // Value injected by FXMLLoader

    @FXML // fx:id="mediumResidential"
    private Button mediumResidential; // Value injected by FXMLLoader

    @FXML // fx:id="highResidential"
    private Button highResidential; // Value injected by FXMLLoader

    @FXML // fx:id="rubbishDump"
    private Button rubbishDump; // Value injected by FXMLLoader

    @FXML // fx:id="hospital"
    private Button hospital; // Value injected by FXMLLoader

    @FXML // fx:id="map"
    private GridPane map; // Value injected by FXMLLoader

    @FXML // fx:id="park"
    private Button park; // Value injected by FXMLLoader

    /**
     * Close the application.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void closeApplication(final ActionEvent event) {
        Runtime.getRuntime().exit(0);
    }

    /**
     * Open the Resources Menu.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void openResourcesMenu(final ActionEvent event) {
        new ResourcesMenuLauncher(new Stage());
    }
    /**
     * Build low residential.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildLowResidential(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.APPARTAMENTO;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build medium residential.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildMediumResidential(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.CONDOMINIO;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build high residential.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildHighResidential(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.GRATTACIELO;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build shopping center.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildShoppingCenter(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.COMMERCIALE;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build factory.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public  void buildFactory(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.FABBRICA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build power plant.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildPowerPlant(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.TERMOELETTRICA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build wind turbine.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildWindTurbine(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.TURBINA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build water tower.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildWaterTower(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.IDRICA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build rubbish dump.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildRubbishDump(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.DISCARICA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build fire fighters.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildFireFighters(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.POMPIERI;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build police station.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildPoliceStation(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.POLIZIA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build hospital.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildHospital(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.OSPEDALE;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build casino.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildCasino(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.CASINO;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build stadium.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildStadium(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.STADIO;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build street.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildStreet(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.STRADA;
        new PositionBuilding(lowResidential);
    }
    /**
     * Build park.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void buildPark(final ActionEvent event) {
        final ConstructionType lowResidential = ConstructionType.PARCO;
        new PositionBuilding(lowResidential);
    }
}
