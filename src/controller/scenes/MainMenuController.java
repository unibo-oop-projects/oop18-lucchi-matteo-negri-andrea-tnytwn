package controller.scenes;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
/*import javafx.util.Pair;
import model.building.Building;
import model.building.ConstructionType;*/
import model.game.GameImpl;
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
     * Start the game.
     * @param event
     *          the click of the mouse
     */
    @FXML
    public void startGame(final ActionEvent event) {
        GameImpl.getGameImpl();
        new GamePlan(event);
        /*GameImpl.getGameImpl().createBuilding(new Building(ConstructionType.APPARTAMENTO, new Pair<Integer, Integer>(1, 1)), new Pair<Integer, Integer>(1, 3));
        GameImpl.getGameImpl().createBuilding(new Building(ConstructionType.TERMOELETTRICA, new Pair<Integer, Integer>(1, 1)), new Pair<Integer, Integer>(1, 1));
        GameImpl.getGameImpl().createBuilding(new Building(ConstructionType.IDRICA, new Pair<Integer, Integer>(1, 1)), new Pair<Integer, Integer>(1, 2));
        GameImpl.getGameImpl().createBuilding(new Building(ConstructionType.FABBRICA, new Pair<Integer, Integer>(1, 1)), new Pair<Integer, Integer>(1, 4));
        */
    }
}
