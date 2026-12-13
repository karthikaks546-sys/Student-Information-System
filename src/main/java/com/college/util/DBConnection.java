package com.college.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/** Creates a JDBC connection to MySQL. Change USER and PASSWORD to match your MySQL. */
public class DBConnection {

    private static final String URL =
            "jdbc:mysql://localhost:3306/student_db?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
    private static final String USER = "root";          // <-- your MySQL username
    private static final String PASSWORD = "Karthik@78928";      // <-- your MySQL password

    public static Connection getConnection() throws SQLException {
        try {
            // Step 1: load the MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("MySQL JDBC Driver not found. Is the connector JAR in WEB-INF/lib?", e);
        }
        // Step 2: open the connection
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
