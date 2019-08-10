package view.scenecreator;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import utility.SystemPropertiesHelper;

/**
 * This class creates the view of the Game Map.
 */
public class GamePlan {

    /**
     * 
     * @param event
     *          the event that started the creation of GamePlan
     */
    public GamePlan(final ActionEvent event) {
        try {
            final AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("/view/scenes/GameMap.fxml"));
            root.setPrefWidth((double) SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION);
            root.setPrefHeight((double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            root.getChildren().get(3).setVisible(false);
            root.getChildren().get(3).setDisable(false);
            final GridPane gridMap = (GridPane) root.getChildren().get(0);
            final ImageView map = (ImageView) root.getChildren().get(1);
            map.setFitWidth((double) (SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION / 4) * 3);
            gridMap.setPrefWidth((double) (SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION / 4) * 3);
            map.setFitHeight((double) (SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION / 4) * 3);
            gridMap.setPrefHeight((double) (SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION / 4) * 3);
            final Scene scene = new Scene(root, (double) SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION, (double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            scene.setOnKeyReleased(e -> {
                if (e.getCode() == KeyCode.ESCAPE) {
                    new PauseMenu();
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
