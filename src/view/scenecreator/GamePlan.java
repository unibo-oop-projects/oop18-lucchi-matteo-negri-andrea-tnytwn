package view.scenecreator;

import javafx.fxml.FXMLLoader;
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
     * @param stage     The stage of the GamePlan.
     */
    public GamePlan(final Stage stage) {
        try {
            final AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("/view/scenes/GameMap.fxml"));
            final Scene scene = new Scene(root, (double) (SystemPropertiesHelper.WIDTH_RESOLUTION / 3) * 2, (double) (SystemPropertiesHelper.HEIGHT_RESOLUTION / 4) * 3);
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
}
