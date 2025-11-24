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

public class LoginController implements Initializable {

    @FXML
    private TextField username;
    @FXML
    private PasswordField password;
    @FXML
    private Button logInBtn;
    @FXML
    private Hyperlink toRegisterSc;

    public static User currentUser;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        username.requestFocus();
    }    

    @FXML
    private void toRegisterSc(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/register.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) toRegisterSc.getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat membuka halaman register: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void login(ActionEvent event) {
        String user = username.getText().trim();
        String pass = password.getText().trim();
        
        if (user.isEmpty() || pass.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Username dan Password tidak boleh kosong!");
            return;
        }
        
        try {
            User validUser = UserDAO.validate(user, pass);
            
            if (validUser != null) {
                currentUser = validUser;
                showAlert(Alert.AlertType.INFORMATION, "Sukses", "Login berhasil! Selamat datang, " + user);
                
                File fxmlFile = new File("src/main/java/view/dashboard.fxml");
                Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
                
                Stage stage = (Stage) logInBtn.getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();
            } else {
                showAlert(Alert.AlertType.ERROR, "Login Gagal", "Username atau Password salah!");
                password.clear();
            }
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Terjadi kesalahan: " + e.getMessage());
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