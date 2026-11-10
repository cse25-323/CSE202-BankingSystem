package com.cse202.banking.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:h2:./bankdb";
    private static final String USER = "sa";
    private static final String PASSWORD = "";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    
    public static void setupDatabase() {
        try (Connection conn = getConnection()) {

            try (PreparedStatement pstmt = conn.prepareStatement("RUNSCRIPT FROM 'classpath:schema.sql'")) {
                pstmt.execute();
            }

            try (PreparedStatement pstmt = conn.prepareStatement("SELECT COUNT(*) FROM users");
                 ResultSet rs = pstmt.executeQuery()) {
                rs.next();
                if (rs.getInt(1) == 0) {
                    try (PreparedStatement load = conn.prepareStatement("RUNSCRIPT FROM 'classpath:data.sql'")) {
                        load.execute();
                    }
                }
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error setting up the database", e);
        }
    }
}

