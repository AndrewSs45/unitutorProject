package config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.PreparedStatement;
import java.util.Properties;
import java.io.InputStream;

public class DatabaseService {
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
                System.err.println("⚠ WARNING: application.properties not found, using defaults");
                setDefaults();
                return;
            }

            Properties props = new Properties();
            props.load(input);

            DB_URL = props.getProperty("db.url", "jdbc:mysql://localhost:3306/grupo2_unitutor?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");
            DB_USER = props.getProperty("db.user", "UniTutorAdmin");
            DB_PASS = props.getProperty("db.password", "UniTutor4dm1n2025");
            DB_DRIVER = props.getProperty("db.driver", "com.mysql.cj.jdbc.Driver");

        } catch (Exception e) {
            System.err.println("Error loading application.properties: " + e.getMessage());
            setDefaults();
        }
    }

    private static void setDefaults() {
        DB_URL = "jdbc:mysql://localhost:3306/grupo2_unitutor?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC";
        DB_USER = "UniTutorAdmin";
        DB_PASS = "UniTutor4dm1n2025";
        DB_DRIVER = "com.mysql.cj.jdbc.Driver";
    }

    private static void initializeDriver() {
        try {
            Class.forName(DB_DRIVER);
            System.out.println("✓ MySQL JDBC Driver loaded: " + DB_DRIVER);
        } catch (ClassNotFoundException e) {
            System.err.println("✗ FATAL: JDBC driver not found");
            System.err.println("  Ensure mysql-connector-java.jar is in classpath (lib/)");
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void initialize() {
        try (Connection conn = getConnection()) {
            if (conn != null) {
                System.out.println("✓ Database connection test: SUCCESS");
                System.out.println("  URL: " + DB_URL.split("\\?")[0]);
            }
        } catch (Exception e) {
            System.err.println("✗ Database connection test FAILED: " + e.getMessage());
        }
    }

    public static Connection getConnection() throws Exception {
        try {
            Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
            conn.setAutoCommit(true);
            return conn;
        } catch (Exception e) {
            System.err.println("✗ Connection error: " + e.getMessage());
            throw e;
        }
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                System.err.println("Warning: Error closing connection: " + e.getMessage());
            }
        }
    }

    public static void closeStatement(Statement stmt) {
        if (stmt != null) {
            try {
                stmt.close();
            } catch (Exception e) {
                System.err.println("Warning: Error closing statement: " + e.getMessage());
            }
        }
    }

    public static void closeResultSet(ResultSet rs) {
        if (rs != null) {
            try {
                rs.close();
            } catch (Exception e) {
                System.err.println("Warning: Error closing resultset: " + e.getMessage());
            }
        }
    }
}
