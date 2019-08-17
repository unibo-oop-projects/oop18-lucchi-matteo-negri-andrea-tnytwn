package view.scenecreator;

//import controller.scenes.ResourcesMenuController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
//import model.game.GameImpl;

/**
 * This class creates the view of the Resources Menu.
 */
public class ResourcesMenuLauncher {

    /**
     * @param stage
     *          the stage of the main menu
     */
    public ResourcesMenuLauncher(final Stage stage) {
        try {
            final AnchorPane root = (AnchorPane) FXMLLoader.load(getClass().getResource("/view/scenes/ResourcesMenu.fxml"));
            final Scene scene = new Scene(root, 600, 380);
//            scene.getStylesheets().add(getClass().getResource("/view/style/style.css").toExternalForm());
            stage.setScene(scene);
            stage.setResizable(false);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
            /*stage.setOnCloseRequest(e -> { 
                ResourcesMenuController.RESOURCEMENUREFRESHTIMER.cancel();
            });*/
        } catch (Exception e) {
                e.printStackTrace();
        }
    }
}
