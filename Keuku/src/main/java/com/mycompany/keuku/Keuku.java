package com.mycompany.keuku;

import java.io.File;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Keuku extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        File fxmlFile = new File("src/main/java/view/login.fxml");
        Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
        
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.setTitle("KeuKu - Aplikasi Keuangan Pribadi");
        stage.setResizable(false);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}