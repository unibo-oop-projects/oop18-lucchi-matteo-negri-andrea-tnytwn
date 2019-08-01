package controller.scenes;

/**
 * Sample Skeleton for 'GameMap.fxml' Controller Class
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Rectangle2D;
import javafx.scene.Cursor;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import view.scenecreator.ResourcesMenuLauncher;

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

    @FXML // fx:id="hBoxEdifice"
    private HBox hBoxEdifice; // Value injected by FXMLLoader

    @FXML // fx:id="backEdifice"
    private Button backEdifice; // Value injected by FXMLLoader

    @FXML // fx:id="road"
    private Button road; // Value injected by FXMLLoader

    @FXML // fx:id="residential"
    private Button residential; // Value injected by FXMLLoader

    @FXML // fx:id="factory"
    private Button factory; // Value injected by FXMLLoader

    @FXML // fx:id="shoppingCenter"
    private Button shoppingCenter; // Value injected by FXMLLoader

    @FXML // fx:id="coalPowerPlant"
    private Button coalPowerPlant; // Value injected by FXMLLoader

    @FXML // fx:id="windTurbine"
    private Button windTurbine; // Value injected by FXMLLoader

    @FXML // fx:id="waterTower"
    private Button waterTower; // Value injected by FXMLLoader

    @FXML // fx:id="policeStation"
    private Button policeStation; // Value injected by FXMLLoader

    @FXML // fx:id="fireFighters"
    private Button fireFighters; // Value injected by FXMLLoader

    @FXML // fx:id="hospital"
    private Button hospital; // Value injected by FXMLLoader

    @FXML // fx:id="park"
    private Button park; // Value injected by FXMLLoader

    @FXML // fx:id="rubbishDump"
    private Button rubbishDump; // Value injected by FXMLLoader

    @FXML // fx:id="stadium"
    private Button stadium; // Value injected by FXMLLoader

    @FXML // fx:id="casino"
    private Button casino; // Value injected by FXMLLoader
 
    @FXML // fx:id="vScroll"
    private Slider vScroll; // Value injected by FXMLLoader

    @FXML // fx:id="hScroll"
    private Slider hScroll; // Value injected by FXMLLoader

    private static final double WIDTH = 900;
    private static final double HEIGHT = 600;
    private double initx;
    private double inity;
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
        this.hBoxButton.setVisible(false);
        this.hBoxButton.setDisable(true);
        this.hBoxEdifice.setVisible(true);
        this.hBoxEdifice.setDisable(false);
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
            final double zoomLvl = this.zoom.getValue();
            final double newValue = (double) ((int) (zoomLvl * 10)) / 10;
            this.labelZoomLvl.setText(newValue + " ");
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
            this.hScroll.setValue(this.offSetX);
            this.vScroll.setValue(HEIGHT - this.offSetY);
            this.imageMap.setViewport(new Rectangle2D(this.offSetX - ((WIDTH / newValue) / 2), this.offSetY - ((HEIGHT / newValue) / 2), WIDTH / newValue, HEIGHT / newValue));
        });
    }

    /**
     * What happens when i click on the button 'resources'.
     * @param event     The click of the mouse
     */
    @FXML
    public void openResourcesMenu(final ActionEvent event) {
        new ResourcesMenuLauncher(new Stage());
    }

    /**
     * What happens when i click on the button 'welfare'.
     * @param event     The click of the mouse
     */
    @FXML
    public void openWelfareMenu(final ActionEvent event) {

    }

    /**
     * What happens when i dragged the mouse when is pressed in the ImageView.
     * @param event     The dragged of the mouse
     */
    @FXML
    public void mouseDragged(final MouseEvent event) {
        this.hScroll.setValue(this.hScroll.getValue() + (initx - event.getSceneX()));
        this.vScroll.setValue(this.vScroll.getValue() - (inity - event.getSceneY()));
        initx = event.getSceneX();
        inity = event.getSceneY();
        final double zoomLvl = this.zoom.getValue();
        final double newValue = (double) ((int) (zoomLvl * 10)) / 10;
        this.hScroll.valueProperty().addListener(e -> {
            offSetX = this.hScroll.getValue();
            if (this.offSetX < (WIDTH / newValue) / 2) {
                this.offSetX = (WIDTH / newValue) / 2;
            }
            if (this.offSetX > WIDTH - ((WIDTH / newValue) / 2)) {
                this.offSetX = WIDTH - ((WIDTH / newValue) / 2);
            }
            this.imageMap.setViewport(new Rectangle2D(this.offSetX - ((WIDTH / newValue) / 2), this.offSetY - ((HEIGHT / newValue) / 2), WIDTH / newValue, HEIGHT / newValue));
        });
        this.vScroll.valueProperty().addListener(e -> {
            offSetY = HEIGHT - this.vScroll.getValue();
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
     * What happens when i pressed the mouse in the ImageView.
     * @param event     The pressed of the mouse
     */
    @FXML
    public void mousePressed(final MouseEvent event) {
        this.imageMap.setCursor(Cursor.CLOSED_HAND);
        initx = event.getSceneX();
        inity = event.getSceneY();
    }

    /**
     * What happens when i released the mouse in the ImageView.
     * @param event     The released of the mouse
     */
    @FXML
    public void mouseReleased(final MouseEvent event) {
        this.imageMap.setCursor(Cursor.OPEN_HAND);
    }

    /**
     * What happens when i click on the button 'backEdifice'.
     * @param event     The click of the mouse
     */
    @FXML
    public void back(final ActionEvent event) {
        this.hBoxButton.setVisible(true);
        this.hBoxButton.setDisable(false);
        this.hBoxEdifice.setVisible(false);
        this.hBoxEdifice.setDisable(true);
    }

    /**
     * What happens when i click on the button 'casino'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildCasino(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'coalPowerPlant'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildCoalPowerPlant(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'factory'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildFactory(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'fireFighters'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildFireFighters(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'hospital'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildHospital(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'park'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildPark(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'policeStation'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildPoliceStation(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'residential'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildResidential(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'road'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildRoad(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'rubbishDump'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildRubbishDump(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'shoppingCenter'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildShoppingCenter(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'stadium'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildStadium(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'waterTower'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildWaterTower(final ActionEvent event) {

    }

    /**
     * What happens when i click on the button 'windTurbine'.
     * @param event     The click of the mouse
     */
    @FXML
    public void buildWindTurbine(final ActionEvent event) {

    }
}
