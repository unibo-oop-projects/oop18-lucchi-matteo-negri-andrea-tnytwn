package controller.scenes;

/**
 * Sample Skeleton for 'GameMap.fxml' Controller Class
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;

/**
 * Controller of the view GamePlan.
 */
public class GamePlanController {

    @FXML // fx:id="paneImage"
    private Pane paneImage; // Value injected by FXMLLoader

    @FXML // fx:id="imageMap"
    private ImageView imageMap; // Value injected by FXMLLoader

    @FXML // fx:id="hBoxButton"
    private HBox hBoxButton; // Value injected by FXMLLoader

    @FXML // fx:id="buildEdifice"
    private Button buildEdifice; // Value injected by FXMLLoader

    @FXML // fx:id="destroy"
    private Button destroy; // Value injected by FXMLLoader

    @FXML // fx:id="zoomMore"
    private Button zoomMore; // Value injected by FXMLLoader

    @FXML // fx:id="zoomLess"
    private Button zoomLess; // Value injected by FXMLLoader

    @FXML // fx:id="resources"
    private Button resources; // Value injected by FXMLLoader

    @FXML // fx:id="welfare"
    private Button welfare; // Value injected by FXMLLoader

    @FXML // fx:id="exit"
    private Button exit; // Value injected by FXMLLoader

    /**
     * What happens when i click on the button 'exit'.
     * @param event     The click of the mouse
     */
    @FXML
    public void closeApplication(final ActionEvent event) {
        Runtime.getRuntime().exit(0);
    }
}
