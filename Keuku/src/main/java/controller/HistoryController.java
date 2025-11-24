package controller;

import DAO.TransactionDAO;
import model.Transaction;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.NumberFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import java.util.ResourceBundle;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class HistoryController implements Initializable {

    @FXML
    private TableView<TransactionRow> transactionTable;
    @FXML
    private TableColumn<TransactionRow, String> colDate;
    @FXML
    private TableColumn<TransactionRow, String> colType;
    @FXML
    private TableColumn<TransactionRow, String> colCategory;
    @FXML
    private TableColumn<TransactionRow, String> colAmount;
    @FXML
    private TableColumn<TransactionRow, String> colDescription;
    @FXML
    private Button btnBack;
    @FXML
    private Button btnDelete;

    private ObservableList<TransactionRow> transactionList;
    private NumberFormat currencyFormat;
    private DateTimeFormatter dateFormatter;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        currencyFormat = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));
        dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        
        colDate.setCellValueFactory(new PropertyValueFactory<>("date"));
        colType.setCellValueFactory(new PropertyValueFactory<>("type"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colAmount.setCellValueFactory(new PropertyValueFactory<>("amount"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));

        loadTransactions();
    }

    private void loadTransactions() {
        transactionList = FXCollections.observableArrayList();
        
        if (LoginController.currentUser != null) {
            List<Transaction> transactions = TransactionDAO.getTransactionsByUser(LoginController.currentUser.getUid());
            
            for (Transaction t : transactions) {
                String date = t.getTransactionDate().format(dateFormatter);
                String type = t.getType().equals("income") ? "Pemasukan" : "Pengeluaran";
                String amount = currencyFormat.format(t.getAmount());
                
                transactionList.add(new TransactionRow(
                    t.getTid().toString(),
                    date,
                    type,
                    t.getCategory(),
                    amount,
                    t.getDescription()
                ));
            }
        }
        
        transactionTable.setItems(transactionList);
    }

    @FXML
    private void deleteTransaction(ActionEvent event) {
        TransactionRow selected = transactionTable.getSelectionModel().getSelectedItem();
        
        if (selected == null) {
            showAlert(Alert.AlertType.WARNING, "Peringatan", "Pilih transaksi yang ingin dihapus!");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Konfirmasi");
        confirm.setHeaderText("Hapus Transaksi");
        confirm.setContentText("Yakin ingin menghapus transaksi ini?");
        
        confirm.showAndWait().ifPresent(response -> {
            if (response.getText().equals("OK")) {
                try {
                    boolean success = TransactionDAO.deleteTransaction(java.util.UUID.fromString(selected.getTid()));
                    
                    if (success) {
                        showAlert(Alert.AlertType.INFORMATION, "Sukses", "Transaksi berhasil dihapus!");
                        loadTransactions();
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Error", "Gagal menghapus transaksi!");
                    }
                } catch (Exception e) {
                    showAlert(Alert.AlertType.ERROR, "Error", "Terjadi kesalahan: " + e.getMessage());
                    e.printStackTrace();
                }
            }
        });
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

    public static class TransactionRow {
        private String tid;
        private String date;
        private String type;
        private String category;
        private String amount;
        private String description;

        public TransactionRow(String tid, String date, String type, String category, String amount, String description) {
            this.tid = tid;
            this.date = date;
            this.type = type;
            this.category = category;
            this.amount = amount;
            this.description = description;
        }

        public String getTid() { return tid; }
        public String getDate() { return date; }
        public String getType() { return type; }
        public String getCategory() { return category; }
        public String getAmount() { return amount; }
        public String getDescription() { return description; }
    }
}