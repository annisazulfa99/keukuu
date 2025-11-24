package DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class BaseDAO {
    private static final String DB_NAME = "keuangan";
    private static final String DB_HOST = "localhost";
    private static final String DB_PORT = "8111";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "";

    public static Connection getCon() {
        Connection con = null;
        try {
            String url = "jdbc:mysql://" + DB_HOST + ":" + DB_PORT + "/" + DB_NAME + "?useSSL=false&serverTimezone=UTC";
            con = DriverManager.getConnection(url, DB_USER, DB_PASS);
            System.out.println("Database connected successfully!");
        } catch (Exception e) {
            System.err.println("Database connection failed!");
            e.printStackTrace();
        }
        return con;
    }

    public static void closeCon(Connection con) {
        try {
            if (con != null && !con.isClosed()) {
                con.close();
                System.out.println("Database connection closed.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}