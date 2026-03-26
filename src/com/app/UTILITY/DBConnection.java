package com.app.UTILITY;
import java.sql.*;

public class DBConnection {
    
    private static final String URL = "jdbc:mysql://localhost:1234/luxbite?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";
    private static final String PASS = "12102002Niranjan";
    
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection conn = DriverManager.getConnection(URL, USER, PASS);
            System.out.println("✅ SUCCESS: Connected to database on port 1234");
            return conn;
        } catch (Exception e) {
            System.err.println("❌ DATABASE CONNECTION FAILED");
            System.err.println("URL: " + URL);
            System.err.println("Error: " + e.getMessage());
            
            if (e.getMessage().contains("Unknown database")) {
                System.err.println("→ Create database named 'luxbite' in MySQL");
            } else if (e.getMessage().contains("Access denied")) {
                System.err.println("→ Wrong password or username");
            } else if (e.getMessage().contains("Connection refused")) {
                System.err.println("→ MySQL not running on port 1234");
            }
            
            e.printStackTrace();
            return null;
        }
    }
}