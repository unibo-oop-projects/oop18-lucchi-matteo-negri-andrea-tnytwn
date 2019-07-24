package view.scenecreator;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Stage;

/**
 * 
 *
 */
public class ResourcesMenuLauncherAttempt {

    /**
     * @param stage
     *          the stage of the main menu
     */
    public ResourcesMenuLauncherAttempt(final Stage stage) {
        try {
            final AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("/view/scenes/ResourcesMenu.fxml"));
            final Scene scene = new Scene(root, 600, 380);
            scene.getStylesheets().add(getClass().getResource("/view/style/style.css").toExternalForm());
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
}
