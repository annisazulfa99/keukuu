package DAO;

import static DAO.BaseDAO.closeCon;
import static DAO.BaseDAO.getCon;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.UUID;
import model.User;

public class UserDAO {
    
    private static PreparedStatement st;
    private static Connection con;

    public static User validate(String username, String password) {
        User u = null;
        try {
            con = getCon();
            String query = "SELECT uid, username, password FROM user WHERE username = ? AND password = ?";
            st = con.prepareStatement(query);
            
            st.setString(1, username);
            st.setString(2, password);
            
            ResultSet rs = st.executeQuery();
            if (rs.next()) {
                u = new User(
                    UUID.fromString(rs.getString("uid")),
                    rs.getString("username"),
                    rs.getString("password")
                );
                System.out.println("User validated: " + username);
            }
        } catch (SQLException e) {
            System.err.println("Error during validation: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeCon(con);
        }
        return u;
    }

    public static User searchByUid(String uid) {
        User u = null;
        try {
            con = getCon();
            String query = "SELECT * FROM user WHERE uid = ?";

            st = con.prepareStatement(query);
            st.setString(1, uid);
            
            ResultSet rsUser = st.executeQuery();
            if (rsUser.next()) {
                u = new User(
                    UUID.fromString(rsUser.getString("uid")),
                    rsUser.getString("username"),
                    rsUser.getString("password")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error searching user: " + e.getMessage());
            e.printStackTrace();
        } finally {
            closeCon(con);
        }
        return u;
    }

    public static boolean registerUser(User u) {
        try {
            con = getCon();
            String query = "INSERT INTO user (uid, username, password) VALUES (?, ?, ?)";
            st = con.prepareStatement(query);
            
            st.setString(1, u.getUid().toString());
            st.setString(2, u.getUsername());
            st.setString(3, u.getPassword());
            
            int result = st.executeUpdate();
            System.out.println("User registered successfully!");
            return result > 0;
        } catch (SQLException e) {
            System.err.println("Error registering user: " + e.getMessage());
            e.printStackTrace();
            return false;
        } finally {
            closeCon(con);
        }
    }
}