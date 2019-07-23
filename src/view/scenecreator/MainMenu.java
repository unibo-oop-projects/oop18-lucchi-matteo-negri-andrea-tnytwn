package view.scenecreator;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * 
 *
 */
public class MainMenu {

    /**
     * 
     * @param stage
     *          the stage of the menu
     */
    public MainMenu(final Stage stage) {
        try {
            final BorderPane root = (BorderPane) FXMLLoader.load(getClass().getResource("/view/scenes/Menu.fxml"));
            final Scene scene = new Scene(root, 1280, 720);
            scene.getStylesheets().add(getClass().getResource("/view/style/application.css").toExternalForm());
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
}
