package controller.scenes;

import java.net.URL;
import java.util.ResourceBundle;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;
import javafx.scene.control.cell.PropertyValueFactory;
import model.resources.*;
import model.game.*;

/**
 *
 */
public class ResourcesMenuController implements Initializable {

    @FXML
    private TableView<Resource> resourcesMenuBigTable;
    @FXML
    private TableView<Resource> resourcesMenuSmallTable;
    @FXML
    private TableColumn<Resource, String> resourcesMenuBigTableIconsColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuBigTableTypeColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuBigTableCurrentColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuBigTableDailyIncomeColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuBigTableDailyCostColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuBigTableDailyTotalColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuSmallTableIconsColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuSmallTableTypeColumn;
    @FXML
    private TableColumn<Resource, String> resourcesMenuSmallTableCurrentColumn;

    /**
     * 
     * @param event
     */
    @FXML
    private void closeApplication(final ActionEvent event) {
        Runtime.getRuntime().exit(0);
    }

    @Override
    public void initialize(URL arg0, ResourceBundle arg1) {
        //resourcesMenuBigTableTypeColumn.setCellValueFactory(new PropertyValueFactory<Resource, String>("type"));
        //resourcesMenuBigTableCurrentColumn.setCellValueFactory(new PropertyValueFactory<Resource, String>("current"));
        //resources_menu_bigTable.getItems().setAll(Game.class.); Devo accedere all'istanza di game
        resourcesMenuBigTable.setTooltip(new Tooltip("WWW"));
    }
}
