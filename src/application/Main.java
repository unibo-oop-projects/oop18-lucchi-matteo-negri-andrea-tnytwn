package application;

import java.io.IOException;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class Main extends Application {

    private Stage primaryStage;
    private BorderPane resourcesMenuRootLayout;
    
    @Override
    public void start(Stage primaryStage) throws Exception {
        this.primaryStage = primaryStage;
        this.primaryStage.setTitle("tinyTown");

        initResourcesMenuRootLayout();
        
        showResourcesMenu();
        /*AnchorPane root = (AnchorPane)FXMLLoader.load(getClass().getResource("ResourcesMenu.fxml"));
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();       
        
        AnchorPane rootLayout;
        FXMLLoader loader = new FXMLLoader();
        loader.setLocation(Main.class.getResource(" ResourcesMenu.fxml"));
        rootLayout = (AnchorPane)loader.load();
        
        // Show the scene containing the root layout.
        Scene scene = new Scene(rootLayout);
        primaryStage.setScene(scene);
        primaryStage.show();*/
    }
    
    /**
     * Initializes the root layout.
     */
    public void initResourcesMenuRootLayout() {
        try {
            // Load root layout from fxml file.
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("ResourcesMenuRootLayout.fxml"));
            this.resourcesMenuRootLayout = (BorderPane) loader.load();
            
            // Show the scene containing the root layout.
            Scene scene = new Scene(this.resourcesMenuRootLayout);
            this.primaryStage.setScene(scene);
            this.primaryStage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Shows the person overview inside the root layout.
     */
    public void showResourcesMenu() {
        try {
            // Load person overview.
            FXMLLoader loader = new FXMLLoader();
            loader.setLocation(Main.class.getResource("ResourcesMenu.fxml"));
            AnchorPane resourcesMenu = (AnchorPane) loader.load();
            
            // Set person overview into the center of root layout.
            this.resourcesMenuRootLayout.setCenter(resourcesMenu);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    /**
     * Returns the main stage.
     * @return
     */
    public Stage getPrimaryStage() {
        return primaryStage;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
