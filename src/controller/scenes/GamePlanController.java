package controller.scenes;

/**
 * Sample Skeleton for 'GameMap.fxml' Controller Class
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Rectangle2D;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;

/**
 * Controller of the view GamePlan.
 */
public class GamePlanController {

    @FXML // fx:id="gridMap"
    private GridPane gridMap; // Value injected by FXMLLoader

    @FXML // fx:id="imageMap"
    private ImageView imageMap; // Value injected by FXMLLoader

    @FXML // fx:id="hBoxButton"
    private HBox hBoxButton; // Value injected by FXMLLoader

    @FXML // fx:id="buildEdifice"
    private Button buildEdifice; // Value injected by FXMLLoader

    @FXML // fx:id="destroy"
    private Button destroy; // Value injected by FXMLLoader

    @FXML // fx:id="labelZoom"
    private Label labelZoom; // Value injected by FXMLLoader

    @FXML // fx:id="zoom"
    private Slider zoom; // Value injected by FXMLLoader

    @FXML // fx:id="labelZoomLvl"
    private Label labelZoomLvl; // Value injected by FXMLLoader

    @FXML // fx:id="resources"
    private Button resources; // Value injected by FXMLLoader

    @FXML // fx:id="welfare"
    private Button welfare; // Value injected by FXMLLoader

    @FXML // fx:id="exit"
    private Button exit; // Value injected by FXMLLoader

    private static final double WIDTH = 900;
    private static final double HEIGHT = 600;
    private double offSetX = WIDTH;
    private double offSetY = HEIGHT;

    /**
     * What happens when i click on the button 'exit'.
     * @param event     The click of the mouse
     */
    @FXML
    public void closeApplication(final ActionEvent event) {
        Runtime.getRuntime().exit(0);
    }

    /**
     * What Happens when i click on the button 'buildEdifice'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildNewEdifice(final ActionEvent event) {

    }

    /**
     * What Happens when i click on the button 'destroy'.
     * @param event     The click of the mouse
     */
    @FXML
    public void destroyRoadOrEdifice(final ActionEvent event) {

    }

    /**
     * What Happens when i move on the slider 'zoom'.
     * @param event     The move of the mouse in the slider
     */
    @FXML
    public void zoomTheMap(final MouseEvent event) {
        zoom.valueProperty().addListener(e -> {
            double zoomLvl = this.zoom.getValue();
            final double newValue = (double) ((int) (zoomLvl * 10)) / 10;
            this.labelZoomLvl.setText(newValue + "");
            if (this.offSetX < (WIDTH / newValue) / 2) {
                this.offSetX = (WIDTH / newValue) / 2;
            }
            if (this.offSetX > WIDTH - ((WIDTH / newValue) / 2)) {
                this.offSetX = WIDTH - ((WIDTH / newValue) / 2);
            }
            if (this.offSetY < (HEIGHT / newValue) / 2) {
                this.offSetY = (HEIGHT / newValue) / 2;
            }
            if (this.offSetY > HEIGHT - ((HEIGHT / newValue) / 2)) {
                this.offSetY = HEIGHT - ((HEIGHT / newValue) / 2);
            }
            this.imageMap.setViewport(new Rectangle2D(this.offSetX - ((WIDTH / newValue) / 2), this.offSetY - ((HEIGHT / newValue) / 2), WIDTH / newValue, HEIGHT / newValue));
        });
    }

    /**
     * What happens when i click on the button 'resources'.
     * @param event     The click of the mouse
     */
    @FXML
    public void openResourcesMenu(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'welfare'.
     * @param event     The click of the mouse
     */
    @FXML
    public void openWelfareMenu(final ActionEvent event) {

    }
}
