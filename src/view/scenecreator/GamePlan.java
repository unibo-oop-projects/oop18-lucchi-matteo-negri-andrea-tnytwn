package view.scenecreator;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;
import utility.SystemPropertiesHelper;

/**
 * 
 *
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
            root.getChildren().get(3).setVisible(false);
            root.getChildren().get(3).setDisable(false);
            final Scene scene = new Scene(root, (double) (SystemPropertiesHelper.WIDTH_RESOLUTION / 3) * 2, (double) (SystemPropertiesHelper.HEIGHT_RESOLUTION / 4) * 3);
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
