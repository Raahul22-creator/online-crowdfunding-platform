package com.fundforward.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public final class DBConnection {
    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        String url = System.getProperty("db.url",
                System.getenv().getOrDefault("DB_URL",
                        "jdbc:mysql://localhost:3306/crowdfunding_db?useSSL=false&serverTimezone=UTC"));
        String user = System.getProperty("db.user", System.getenv().getOrDefault("DB_USER", "root"));
        String password = System.getProperty("db.password", System.getenv().getOrDefault("DB_PASSWORD", ""));
        if (url == null || url.isBlank() || user == null || user.isBlank() || password == null) {
            throw new SQLException("Database configuration is missing.");
        }
        return DriverManager.getConnection(url, user, password);
    }
}
