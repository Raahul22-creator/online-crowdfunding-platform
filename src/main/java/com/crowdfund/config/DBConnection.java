package com.crowdfund.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL =
        System.getenv().getOrDefault(
            "DB_URL",
            "jdbc:mysql://gateway01.ap-northeast-1.prod.aws.tidbcloud.com:4000/crowdfunding_db?sslMode=VERIFY_IDENTITY"
        );

    private static final String USER =
        System.getenv().getOrDefault("DB_USER", "2EX8d8wnhfKth7m.root");

    private static final String PASSWORD =
        System.getenv().getOrDefault("DB_PASSWORD", "Iz6c6UghNRTNswic");

    private DBConnection() {}

    public static Connection getConnection() throws SQLException {
        if (USER.isEmpty() || PASSWORD.isEmpty()) {
            throw new SQLException("Database credentials are missing.");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}