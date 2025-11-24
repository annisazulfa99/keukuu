package DAO;

import static DAO.BaseDAO.closeCon;
import static DAO.BaseDAO.getCon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import model.Transaction;

public class TransactionDAO {
    
    private static PreparedStatement st;
    private static Connection con;

    public static boolean addTransaction(Transaction t) {
        try {
            con = getCon();
            String query = "INSERT INTO transaction (tid, uid, type, amount, category, description, transaction_date) VALUES (?, ?, ?, ?, ?, ?, ?)";
            st = con.prepareStatement(query);
            
            st.setString(1, t.getTid().toString());
            st.setString(2, t.getUid().toString());
            st.setString(3, t.getType());
            st.setDouble(4, t.getAmount());
            st.setString(5, t.getCategory());
            st.setString(6, t.getDescription());
            st.setTimestamp(7, Timestamp.valueOf(t.getTransactionDate()));
            
            int result = st.executeUpdate();
            System.out.println("Transaction added successfully!");
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error adding transaction: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeCon(con);
        }
    }

    public static List<Transaction> getTransactionsByUser(UUID uid) {
        List<Transaction> transactions = new ArrayList<>();
        try {
            con = getCon();
            String query = "SELECT * FROM transaction WHERE uid = ? ORDER BY transaction_date DESC";
            st = con.prepareStatement(query);
            st.setString(1, uid.toString());
            
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                Transaction t = new Transaction(
                    UUID.fromString(rs.getString("tid")),
                    UUID.fromString(rs.getString("uid")),
                    rs.getString("type"),
                    rs.getDouble("amount"),
                    rs.getString("category"),
                    rs.getString("description"),
                    rs.getTimestamp("transaction_date").toLocalDateTime()
                );
                transactions.add(t);
            }
        } catch (SQLException e) {
            System.err.println("Error getting transactions: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeCon(con);
        }
        return transactions;
    }

    public static double getTotalIncome(UUID uid) {
        double total = 0;
        try {
            con = getCon();
            String query = "SELECT SUM(amount) as total FROM transaction WHERE uid = ? AND type = 'income'";
            st = con.prepareStatement(query);
            st.setString(1, uid.toString());
            
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                total = rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.err.println("Error calculating income: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeCon(con);
        }
        return total;
    }

    public static double getTotalExpense(UUID uid) {
        double total = 0;
        try {
            con = getCon();
            String query = "SELECT SUM(amount) as total FROM transaction WHERE uid = ? AND type = 'expense'";
            st = con.prepareStatement(query);
            st.setString(1, uid.toString());
            
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                total = rs.getDouble("total");
            }
        } catch (SQLException e) {
            System.err.println("Error calculating expense: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeCon(con);
        }
        return total;
    }

    public static boolean deleteTransaction(UUID tid) {
        try {
            con = getCon();
            String query = "DELETE FROM transaction WHERE tid = ?";
            st = con.prepareStatement(query);
            st.setString(1, tid.toString());
            
            int result = st.executeUpdate();
            System.out.println("Transaction deleted successfully!");
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error deleting transaction: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeCon(con);
        }
    }
}