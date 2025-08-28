package com.bank.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/bankdb";
    private static final String USER = "root";  // replace with your MySQL username
    private static final String PASSWORD = "Sai123@#"; // replace with your MySQL password

    public static Connection getConnection() {
        Connection conn = null;
        try {
            // Explicitly load the MySQL driver (optional in JDBC 4+, but safe)
            Class.forName("com.mysql.cj.jdbc.Driver");

            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("✅ Database Connected Successfully!");
        } catch (ClassNotFoundException e) {
            System.err.println("❌ MySQL JDBC Driver not found. Add it to the classpath.");
            e.printStackTrace();
        } catch (SQLException e) {
            System.err.println("❌ Connection Failed! Check DB URL/credentials.");
            e.printStackTrace();
        }
        return conn;
    }
}
