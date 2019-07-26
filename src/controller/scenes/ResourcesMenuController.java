package controller.scenes;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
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
public class ResourcesMenuController {

    @FXML
    private TableView<DisposableResource> resourcesMenuBigTable;
    @FXML
    private TableView<DisposableResource> resourcesMenuSmallTable;
    @FXML
    private TableColumn<DisposableResource, String> resourcesMenuBigTableIconsColumn;
    @FXML
    private TableColumn<DisposableResource, String> resourcesMenuBigTableTypeColumn;
    @FXML
    private TableColumn<DisposableResource, Integer> resourcesMenuBigTableCurrentColumn;
    @FXML
    private TableColumn<DisposableResource, Integer> resourcesMenuBigTableDailyIncomeColumn;
    @FXML
    private TableColumn<DisposableResource, Integer> resourcesMenuBigTableDailyCostColumn;
    @FXML
    private TableColumn<DisposableResource, Integer> resourcesMenuBigTableDailyTotalColumn;
    @FXML
    private TableColumn<DisposableResource, String> resourcesMenuSmallTableIconsColumn;
    @FXML
    private TableColumn<DisposableResource, String> resourcesMenuSmallTableTypeColumn;
    @FXML
    private TableColumn<DisposableResource, Integer> resourcesMenuSmallTableCurrentColumn;

    /*public ObservableList<DisposableResource> currentResources = FXCollections.observableArrayList(
                //---
            );*/

/**
 * A class used for displaying all the informations about a resource.
 */
    public class DisposableResource {
        private final Resource res;
        private final Integer inc;
        private final Integer cos;
        private final Integer tot;

        /**
         * Default Constructor.
         * @param resource
         *      The Resource.
         * @param income
         *      The daily Income.
         * @param cost
         *      The daily Cost.
         */
        public DisposableResource(final Resource resource, final int income, final int cost) {
            this.res = resource;
            this.inc = income;
            this.cos = cost;
            this.tot = income - cost;
        }

        /**
         * @return the resource
         */
        public Resource getRes() {
            return res;
        }

        /**
         * @return the daily income
         */
        public Integer getInc() {
            return inc;
        }

        /**
         * @return the daily cost
         */
        public Integer getCos() {
            return cos;
        }

        /**
         * @return the daily total
         */
        public Integer getTot() {
            return tot;
        }
    }

    /**
     * 
     * @param event
     */
    @FXML
    private void closeApplication(final ActionEvent event) {
        Runtime.getRuntime().exit(0);
    }

    /**
     * Initializes the table.
     */
    public void initialize() {
        //resourcesMenuBigTableTypeColumn.setCellValueFactory(new PropertyValueFactory<Resource, String>("type"));
        //resourcesMenuBigTableCurrentColumn.setCellValueFactory(new PropertyValueFactory<Resource, String>("current"));
        //resources_menu_bigTable.getItems().setAll(Game.class.); Devo accedere all'istanza di game
        resourcesMenuBigTable.setTooltip(new Tooltip("WWW"));
    }
}
