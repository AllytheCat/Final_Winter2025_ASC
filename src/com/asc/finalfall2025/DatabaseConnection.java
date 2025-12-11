package com.asc.finalfall2025;

import java.sql.Connection;
import java.sql.DriverManager;

public class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/final_exam_db";

    public static Connection getConnection() {
        try {
            // Read environment variables
            String user = System.getenv("MYSQL_USER");
            String password = System.getenv("MYSQL_PASSWORD");

            // Check for missing values
            if (user == null || password == null) {
                System.out.println("ERROR: Environment variables MYSQL_USER or MYSQL_PASSWORD not set!");
                System.out.println("MYSQL_USER = " + user);
                System.out.println("MYSQL_PASSWORD = " + password);
                return null;
            }

            // Connect to database
            Connection conn = DriverManager.getConnection(URL, user, password);
            System.out.println("Database connection successful!");
            return conn;

        } catch (Exception e) {
            System.out.println("Database connection failed:");
            e.printStackTrace();
            return null;
        }
    }
}
