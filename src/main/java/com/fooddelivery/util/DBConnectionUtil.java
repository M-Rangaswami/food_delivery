package com.fooddelivery.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class responsible for creating and closing JDBC connections.
 * Update DB_URL, DB_USER and DB_PASSWORD to match your local MySQL setup.
 */
public class DBConnectionUtil {

	private final static String DB_URL="jdbc:mysql://localhost:3306/fooddelivery";
	private final static String DB_USER="root";
	private final static String DB_PASSWORD="Ranga@$170903";
	//static Connection con;
    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC Driver not found on classpath.", e);
        }
    }

    private DBConnectionUtil() {
        // prevent instantiation
    }

    /**
     * Opens and returns a new JDBC connection.
     * Callers are responsible for closing it (try-with-resources recommended).
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
    }

    /**
     * Safely closes a connection, swallowing SQLExceptions (logs to stderr).
     */
    public static void closeConnection(Connection connection) {
        if (connection != null) {
            try {
                connection.close();
            } catch (SQLException e) {
                System.err.println("Error closing connection: " + e.getMessage());
            }
        }
    }
}
