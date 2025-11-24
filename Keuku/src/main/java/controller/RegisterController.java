package controller;

import DAO.UserDAO;
import model.User;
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
import javafx.scene.control.Hyperlink;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController implements Initializable {

    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private PasswordField confirmPassword;
    @FXML
    private Button registerBtn;
    @FXML
    private Hyperlink toLoginSc;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        username.requestFocus();
    }    

    @FXML
    private void toLoginSc(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/login.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) toLoginSc.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat membuka halaman login: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void register(ActionEvent event) {
        String user = username.getText().trim();
        String pass = password.getText().trim();
        String confirmPass = confirmPassword.getText().trim();
        
        if (user.isEmpty() || pass.isEmpty() || confirmPass.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Semua field harus diisi!");
            return;
        }
        
        if (user.length() < 4) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Username minimal 4 karakter!");
            return;
        }
        
        if (pass.length() < 6) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Password minimal 6 karakter!");
            return;
        }
        
        if (!pass.equals(confirmPass)) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Password dan Konfirmasi Password tidak cocok!");
            confirmPassword.clear();
            return;
        }
        
        try {
            User newUser = new User(user, pass);
            boolean success = UserDAO.registerUser(newUser);
            
            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Sukses", "Registrasi berhasil! Silakan login.");
                
                File fxmlFile = new File("src/main/java/view/login.fxml");
                Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
                
                Stage stage = (Stage) registerBtn.getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Registrasi gagal! Username mungkin sudah digunakan.");
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Registrasi gagal: " + e.getMessage());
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