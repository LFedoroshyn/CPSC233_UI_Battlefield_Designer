package rw.app;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Main class for the PredaCon VS Maximal battle editor gui
 * @Author Logan Fedoroshyn
 * @Email logan.fedoroshyn@ucalgary.ca
 * @Tutorial T4
 * @Date 2025-04-07
 */
public class Main extends Application {

    public static final String version = "2.0";

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Main.class.getResource("Main.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 800, 600);
        //Students edit here to set up the scene
        stage.setScene(scene);
        stage.show();
        stage.setTitle("Robot Wars World Editor, v" + version);
    }
}