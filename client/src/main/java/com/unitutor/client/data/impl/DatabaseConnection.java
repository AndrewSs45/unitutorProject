package com.unitutor.client.data.impl;

@Deprecated
public class DatabaseConnection {

    @Deprecated
    public static Object getConnection() {
        throw new UnsupportedOperationException(
                "DatabaseConnection is deprecated. Use ApiClient instead for REST API calls.");
    }

    public static void closeQuietly(AutoCloseable resource) {
        if (resource != null) {
            try {
                resource.close();
            } catch (Exception e) {
            }
        }
    }
}
