package controller;

import DAO.TransactionDAO;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.NumberFormat;
import java.util.Locale;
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

public class DashboardController implements Initializable {

    @FXML
    private Label welcomeLabel;
    @FXML
    private Label totalIncomeLabel;
    @FXML
    private Label totalExpenseLabel;
    @FXML
    private Label balanceLabel;
    @FXML
    private Button btnTransaction;
    @FXML
    private Button btnHistory;
    @FXML
    private Button btnProfile;
    @FXML
    private Button btnLogout;

    private NumberFormat currencyFormat;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        
        if (LoginController.currentUser != null) {
            welcomeLabel.setText("Selamat Datang, " + LoginController.currentUser.getUsername() + "!");
            loadDashboardData();
        }
    }

    private void loadDashboardData() {
        try {
            double income = TransactionDAO.getTotalIncome(LoginController.currentUser.getUid());
            double expense = TransactionDAO.getTotalExpense(LoginController.currentUser.getUid());
            double balance = income - expense;

            totalIncomeLabel.setText(currencyFormat.format(income));
            totalExpenseLabel.setText(currencyFormat.format(expense));
            balanceLabel.setText(currencyFormat.format(balance));
            
            if (balance < 0) {
                balanceLabel.setStyle("-fx-text-fill: red;");
            } else {
                balanceLabel.setStyle("-fx-text-fill: green;");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void goToTransaction(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/transaction.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) btnTransaction.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat membuka halaman transaksi");
            e.printStackTrace();
        }
    }

    @FXML
    private void goToHistory(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/history.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) btnHistory.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat membuka halaman history");
            e.printStackTrace();
        }
    }

    @FXML
    private void goToProfile(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/profile.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) btnProfile.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat membuka halaman profile");
            e.printStackTrace();
        }
    }

    @FXML
    private void logout(ActionEvent event) {
        try {
            LoginController.currentUser = null;
            
            File fxmlFile = new File("src/main/java/view/login.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) btnLogout.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.show();
        } catch (IOException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Tidak dapat logout");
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