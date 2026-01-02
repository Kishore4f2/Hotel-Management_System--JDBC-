package com.hotel.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/hotel_db";
    private static final String USERNAME = "root";
    private static final String PASSWORD = "kishore";

    public static Connection getConnection() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Check for Heroku Environment Variables
            String dbUrl = System.getenv("JDBC_DATABASE_URL");
            String dbUser = System.getenv("JDBC_DATABASE_USERNAME");
            String dbPass = System.getenv("JDBC_DATABASE_PASSWORD");

            if (dbUrl != null) {
                // Running on Heroku (or env vars set)
                return DriverManager.getConnection(dbUrl, dbUser, dbPass);
            } else {
                // Running Logicallly (Fallback)
                return DriverManager.getConnection(URL, USERNAME, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            throw new SQLException("Database Driver not found.");
        }
    }
}
