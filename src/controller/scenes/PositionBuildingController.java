package controller.scenes;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

/**
 * 
 */
public class PositionBuildingController {

    @FXML // fx:id="confirm"
    private Button confirm; // Value injected by FXMLLoader

    @FXML // fx:id="cancel"
    private Button cancel; // Value injected by FXMLLoader

    @FXML // fx:id="cost"
    private Label cost; // Value injected by FXMLLoader

    @FXML // fx:id="column"
    private TextField column; // Value injected by FXMLLoader

    @FXML // fx:id="row"
    private TextField row; // Value injected by FXMLLoader

    @FXML // fx:id="type"
    private Label type; // Value injected by FXMLLoader
}
