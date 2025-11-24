package controller;

import DAO.TransactionDAO;
import model.Transaction;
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
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class TransactionController implements Initializable {

    @FXML
    private ComboBox<String> typeCombo;
    @FXML
    private TextField amountField;
    @FXML
    private ComboBox<String> categoryCombo;
    @FXML
    private TextArea descriptionArea;
    @FXML
    private Button btnSave;
    @FXML
    private Button btnCancel;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        typeCombo.getItems().addAll("income", "expense");
        typeCombo.setValue("expense");
        
        categoryCombo.getItems().addAll(
            "Makanan & Minuman",
            "Transport",
            "Belanja",
            "Hiburan",
            "Tagihan",
            "Kesehatan",
            "Pendidikan",
            "Gaji",
            "Investasi",
            "Lainnya"
        );
        categoryCombo.setValue("Lainnya");
    }

    @FXML
    private void saveTransaction(ActionEvent event) {
        String type = typeCombo.getValue();
        String amountStr = amountField.getText().trim();
        String category = categoryCombo.getValue();
        String description = descriptionArea.getText().trim();

        if (amountStr.isEmpty() || category.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Amount dan Category harus diisi!");
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            
            if (amount <= 0) {
                showAlert(Alert.AlertType.WARNING, "Peringatan", "Amount harus lebih dari 0!");
                return;
            }

            Transaction transaction = new Transaction();
            transaction.setUid(LoginController.currentUser.getUid());
            transaction.setType(type);
            transaction.setAmount(amount);
            transaction.setCategory(category);
            transaction.setDescription(description);

            boolean success = TransactionDAO.addTransaction(transaction);

            if (success) {
                showAlert(Alert.AlertType.INFORMATION, "Sukses", "Transaksi berhasil disimpan!");
                goToDashboard(event);
            } else {
                showAlert(Alert.AlertType.ERROR, "Error", "Gagal menyimpan transaksi!");
            }
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Amount harus berupa angka!");
        } catch (Exception e) {
            showAlert(Alert.AlertType.ERROR, "Error", "Terjadi kesalahan: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void goToDashboard(ActionEvent event) {
        try {
            File fxmlFile = new File("src/main/java/view/dashboard.fxml");
            Parent root = FXMLLoader.load(fxmlFile.toURI().toURL());
            
            Stage stage = (Stage) btnCancel.getScene().getWindow();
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