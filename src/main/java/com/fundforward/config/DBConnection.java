package com.fundforward.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        String testUrl = System.getenv("TEST_DB_URL");
        String testUser = System.getenv("TEST_DB_USER");
        String testPassword = System.getenv("TEST_DB_PASSWORD");

        if (testUrl != null && !testUrl.isBlank()) {
            if (!testUrl.toLowerCase().contains("test")) {
                throw new SQLException("TEST_DB_URL must point to a separate database whose name contains 'test'.");
            }
            if (testUser == null || testUser.isBlank() || testPassword == null) {
                throw new SQLException("Test database credentials are missing.");
            }
            return DriverManager.getConnection(testUrl, testUser, testPassword);
        }

        String url = System.getenv().getOrDefault(
                "DB_URL", "jdbc:mysql://localhost:3306/crowdfunding_db?useSSL=false&serverTimezone=UTC");
        String user = System.getenv().getOrDefault("DB_USER", "root");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "");
        return DriverManager.getConnection(url, user, password);
    }
}
