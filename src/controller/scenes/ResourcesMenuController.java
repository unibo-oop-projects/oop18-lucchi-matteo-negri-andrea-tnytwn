package controller.scenes;

import java.net.URL;
import java.util.ResourceBundle;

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
public class ResourcesMenuController implements Initializable {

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

    private ObservableList<DisposableResource> currentResources;

/**
 * A class used for displaying all the informations about a resource.
 */
    public class DisposableResource {
        private final Resource res;
        private Integer inc;
        private Integer cos;
        private Integer tot;

        /**
         * The default constructor.
         * @param resource
         *      The Resource to be presented.
         */
        public DisposableResource(final Resource resource/*, final int income, final int cost*/) {
            this.res = resource;
            /*this.inc = income;
            this.cos = cost;
            this.tot = income - cost;*/
        }

         /** Used for adding the daily statistics.
         * @param income
         *      The daily income.
         * @param cost
         *      The daily cost.

        public void addDailyStats(final int income, final int cost) {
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
            return this.inc;
        }

        /**
         * @return the daily cost
         */
        public Integer getCos() {
            return this.cos;
        }

        /**
         * @return the daily total
         */
        public Integer getTot() {
            return this.tot;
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

    @Override
    public final void initialize(final URL location, final ResourceBundle resources) {

    }
}
