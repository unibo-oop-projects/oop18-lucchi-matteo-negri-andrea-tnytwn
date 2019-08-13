package view.scenecreator;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
//import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import model.building.ConstructionType;
import model.game.GameImpl;
import utility.SystemPropertiesHelper;

/**
 * This class creates the view of the Game Map.
 */
public class GamePlan {


    /**
     * @param event
     *          the event that started the creation of GamePlan
     */
    public GamePlan(final ActionEvent event) {
        try {
            final BorderPane root = (BorderPane) FXMLLoader.load(getClass().getResource("/view/scenes/GameMap.fxml"));
            root.setPrefWidth((double) SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION);
            root.setPrefHeight((double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            final VBox buildingsMenu = (VBox) root.getChildren().get(1);
            Button btn = (Button) buildingsMenu.getChildren().get(0);
            buildingsMenu.setPrefHeight((double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            buildingsMenu.setPrefWidth((double) btn.getPrefWidth());
            buildingsMenu.setSpacing((double) SystemPropertiesHelper.DEFAULT_SPACING / ConstructionType.values().length);
            final VBox menu = (VBox) root.getChildren().get(2);
            btn = (Button) menu.getChildren().get(0);
            menu.setPrefHeight((double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            menu.setPrefWidth((double) btn.getPrefWidth());
            menu.setSpacing((double) SystemPropertiesHelper.DEFAULT_SPACING);
            final Scene scene = new Scene(root, (double) SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION, (double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            scene.setOnKeyReleased(e -> {
                if (e.getCode() == KeyCode.ESCAPE) {
                    new PauseMenu(GameImpl.getGameImpl().stopTime());
                }
            });
            final Stage gamePlan = new Stage();
            gamePlan.setTitle("Tiny Town");
            gamePlan.setScene(scene);
            gamePlan.setResizable(false);
            gamePlan.show();
            ((Node) (event.getSource())).getScene().getWindow().hide();
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
}
