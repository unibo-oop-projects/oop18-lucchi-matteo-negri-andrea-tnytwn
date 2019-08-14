package view.scenecreator;


import controller.scenes.PositionBuildingController;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.control.Label;
import javafx.stage.Modality;
import javafx.stage.Stage;
import model.building.ConstructionType;
import utility.SystemPropertiesHelper;

/**
 * 
 */
public class PositionBuilding {

    /**
     * 
     * @param type
     *          type of construction.
     */
    public PositionBuilding(final ConstructionType type) {
        try {
            final FXMLLoader newBuilding = new FXMLLoader(getClass().getResource("/view/scenes/PositionBuilding.fxml"));
            newBuilding.setController(new PositionBuildingController(type));
            final BorderPane root = (BorderPane) newBuilding.load();
            root.setPrefWidth((double) SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION);
            root.setPrefHeight((double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION);
            final Label labelType = (Label) ((HBox) ((VBox) root.getChildren().get(1)).getChildren().get(0)).getChildren().get(1);
            labelType.setText(" " + type.getType());
            final Label labelCost = (Label) ((HBox) ((VBox) root.getChildren().get(1)).getChildren().get(1)).getChildren().get(1);
            labelCost.setText(" " + type.getCost().toString());
//            final VBox buttons = (VBox) root.getChildren().get(0);
//            buttons.setSpacing((double) SystemPropertiesHelper.DEFAULT_SPACING);
            final Scene scene = new Scene(root, (double) SystemPropertiesHelper.PREFERRED_WIDTH_RESOLUTION / 3, (double) SystemPropertiesHelper.PREFERRED_HEIGHT_RESOLUTION / 3);
            final Stage stage = new Stage();
            stage.setScene(scene);
            stage.setResizable(false);
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
//            PauseMenuController.setRemainingTime(time);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
