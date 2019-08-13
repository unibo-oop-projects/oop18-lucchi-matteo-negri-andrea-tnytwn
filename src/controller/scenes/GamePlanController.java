package controller.scenes;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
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
}
