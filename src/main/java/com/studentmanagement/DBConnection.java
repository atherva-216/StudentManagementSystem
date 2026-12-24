
package com.studentmanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static final String URL = System.getenv("DB_URL");
    private static final String USER = System.getenv("DB_USER");
    private static final String PASSWORD = System.getenv("DB_PASSWORD");

    public static Connection getConnection() throws SQLException, ClassNotFoundException {

        Class.forName("com.mysql.cj.jdbc.Driver");

        if (URL == null || USER == null || PASSWORD == null) {
            throw new IllegalStateException("Database environment variables are missing!");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
