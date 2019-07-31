package controller.scenes;

/**
 * Sample Skeleton for 'Menu.fxml' Controller Class
 */

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import view.scenecreator.GamePlan;

/**
 * Controller of the view MainMenu.
 */
public class MainMenuController {

    @FXML // fx:id="play"
    private Button play; // Value injected by FXMLLoader

    @FXML // fx:id="exit"
    private Button exit; // Value injected by FXMLLoader

    @FXML // fx:id="logo"
    private ImageView logo; // Value injected by FXMLLoader

    @FXML // fx:id="option"
    private Button options; // Value injected by FXMLLoader

    /**
     * 
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void closeApplication(final ActionEvent event) {
        Runtime.getRuntime().exit(0);
    }

    /**
     * 
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void startGame(final ActionEvent event) {
        new GamePlan(event);
    }
}
