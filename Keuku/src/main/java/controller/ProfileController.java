package controller;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.ResourceBundle;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

public class ProfileController implements Initializable {

    @FXML
    private Label usernameLabel;
    @FXML
    private Label uidLabel;
    @FXML
    private Button btnBack;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        if (LoginController.currentUser != null) {
            usernameLabel.setText(LoginController.currentUser.getUsername());
            uidLabel.setText(LoginController.currentUser.getUid().toString());
        }
    }

    @FXML
    private void goToDashboard(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/dashboard.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) btnBack.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat kembali ke dashboard");
            e.printStackTrace();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String message) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}