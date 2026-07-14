package com.unitutor.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Properties;
import java.io.InputStream;

public class DatabaseService {
    private static final Logger log = LoggerFactory.getLogger(DatabaseService.class);

    private static String DB_URL;
    private static String DB_USER;
    private static String DB_PASS;
    private static String DB_DRIVER;

    static {
        loadConfiguration();
        initializeDriver();
    }

    private static void loadConfiguration() {
        try (InputStream input = DatabaseService.class.getClassLoader()
                .getResourceAsStream("application.properties")) {
            if (input == null) {
                log.warn("application.properties not found, using defaults");
                setDefaults();
                return;
            }

            Properties props = new Properties();
            props.load(input);

            DB_URL = props.getProperty("db.url", "jdbc:mysql://localhost:3306/grupo2_unitutor?useSSL=true&serverTimezone=UTC");
            DB_USER = props.getProperty("db.user", "");
            DB_PASS = props.getProperty("db.password", "");
            DB_DRIVER = props.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");

        } catch (Exception e) {
            log.error("Error loading application.properties: {}", e.getMessage());
            setDefaults();
        }
    }

    private static void setDefaults() {
        log.error("CREDENTIALS_NOT_CONFIGURED: Set db.user and db.password in application.properties or env vars");
        DB_URL = null;
        DB_USER = null;
        DB_PASS = null;
        DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    }

    private static void initializeDriver() {
        try {
            Class.forName(DB_DRIVER);
            log.info("MySQL JDBC Driver loaded: {}", DB_DRIVER);
        } catch (ClassNotFoundException e) {
            log.error("FATAL: JDBC driver not found. Ensure mysql-connector-java.jar is in classpath");
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void initialize() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                log.info("Database connection test: SUCCESS - URL: {}", DB_URL.split("\\?")[0]);
            }
        } catch (Exception e) {
            log.error("Database connection test FAILED: {}", e.getMessage());
        }
    }

    public static Connection getConnection() throws Exception {
        if (DB_URL == null || DB_USER == null || DB_PASS == null) {
            throw new Exception("Database credentials not configured. Set db.user and db.password in application.properties");
        }
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            conn.setAutoCommit(true);
            return conn;
        } catch (Exception e) {
            log.error("Connection error: {}", e.getMessage());
            throw e;
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                log.warn("Error closing connection: {}", e.getMessage());
            }
        }
    }

    public static void closeStatement(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (Exception e) {
                log.warn("Error closing statement: {}", e.getMessage());
            }
        }
    }

    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (Exception e) {
                log.warn("Error closing resultset: {}", e.getMessage());
            }
        }
    }
}
