package unitutor.data.impl;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.nio.charset.StandardCharsets;

public class ApiClient {

    private static final String API_BASE_URL = System.getenv().getOrDefault(
            "API_BASE_URL",
            "http://localhost:8080");

    private static final int TIMEOUT = Integer.parseInt(
            System.getenv().getOrDefault("API_TIMEOUT", "5000"));

    static {
        // API Client initialized
    }

    private ApiClient() {
    }

    private static URI buildUri(String endpoint) {
        try {
            if (endpoint == null || endpoint.trim().isEmpty()) {
                throw new IllegalArgumentException("Endpoint cannot be null or empty");
            }

            String fullUrl;
            if (endpoint.startsWith("http://") || endpoint.startsWith("https://")) {
                fullUrl = endpoint;
            } else if (endpoint.startsWith("/api/")) {
                fullUrl = API_BASE_URL + endpoint;
            } else {
                fullUrl = API_BASE_URL + "/api" + endpoint;
            }

            return URI.create(fullUrl);
        } catch (IllegalArgumentException e) {
            System.err.println("[ERROR] Invalid URI: " + endpoint);
            throw new RuntimeException("Cannot build URI", e);
        }
    }

    private static String readResponse(InputStream inputStream) throws IOException {
        StringBuilder response = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
        }
        return response.toString();
    }

    public static String get(String endpoint) throws IOException {
        if (endpoint == null || endpoint.trim().isEmpty()) {
            throw new IllegalArgumentException("Endpoint cannot be null or empty");
        }

        URI uri = buildUri(endpoint);
        HttpURLConnection conn = (HttpURLConnection) uri.toURL().openConnection();

        try {
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(TIMEOUT);
            conn.setReadTimeout(TIMEOUT);
            conn.setRequestProperty("Content-Type", "application/json");

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                return readResponse(conn.getInputStream());
            } else if (responseCode == HttpURLConnection.HTTP_NOT_FOUND) {
                System.err.println("[WARNING] Endpoint not found: " + uri);
                return null;
            } else {
                throw new IOException("HTTP " + responseCode + ": " + conn.getResponseMessage());
            }
        } catch (IOException e) {
            System.err.println("[ERROR] GET " + uri + " - " + e.getMessage());
            throw e;
        } finally {
            conn.disconnect();
        }
    }

    public static String post(String endpoint, String jsonBody) throws IOException {
        if (endpoint == null || endpoint.trim().isEmpty()) {
            throw new IllegalArgumentException("Endpoint cannot be null or empty");
        }
        if (jsonBody == null || jsonBody.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON body cannot be null or empty");
        }

        URI uri = buildUri(endpoint);
        HttpURLConnection conn = (HttpURLConnection) uri.toURL().openConnection();

        try {
            conn.setRequestMethod("POST");
            conn.setConnectTimeout(TIMEOUT);
            conn.setReadTimeout(TIMEOUT);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonBody.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK ||
                    responseCode == HttpURLConnection.HTTP_CREATED) {
                return readResponse(conn.getInputStream());
            } else {
                throw new IOException("HTTP " + responseCode + ": " + conn.getResponseMessage());
            }
        } catch (IOException e) {
            System.err.println("[ERROR] POST " + uri + " - " + e.getMessage());
            throw e;
        } finally {
            conn.disconnect();
        }
    }

    public static String put(String endpoint, String jsonBody) throws IOException {
        if (endpoint == null || endpoint.trim().isEmpty()) {
            throw new IllegalArgumentException("Endpoint cannot be null or empty");
        }
        if (jsonBody == null || jsonBody.trim().isEmpty()) {
            throw new IllegalArgumentException("JSON body cannot be null or empty");
        }

        URI uri = buildUri(endpoint);
        HttpURLConnection conn = (HttpURLConnection) uri.toURL().openConnection();

        try {
            conn.setRequestMethod("PUT");
            conn.setConnectTimeout(TIMEOUT);
            conn.setReadTimeout(TIMEOUT);
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setDoOutput(true);

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonBody.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();

            if (responseCode == HttpURLConnection.HTTP_OK) {
                return readResponse(conn.getInputStream());
            } else {
                throw new IOException("HTTP " + responseCode + ": " + conn.getResponseMessage());
            }
        } catch (IOException e) {
            System.err.println("[ERROR] PUT " + uri + " - " + e.getMessage());
            throw e;
        } finally {
            conn.disconnect();
        }
    }

    public static boolean delete(String endpoint) throws IOException {
        if (endpoint == null || endpoint.trim().isEmpty()) {
            throw new IllegalArgumentException("Endpoint cannot be null or empty");
        }

        URI uri = buildUri(endpoint);
        HttpURLConnection conn = (HttpURLConnection) uri.toURL().openConnection();

        try {
            conn.setRequestMethod("DELETE");
            conn.setConnectTimeout(TIMEOUT);
            conn.setReadTimeout(TIMEOUT);
            conn.setRequestProperty("Content-Type", "application/json");

            int responseCode = conn.getResponseCode();

            return responseCode == HttpURLConnection.HTTP_OK ||
                    responseCode == HttpURLConnection.HTTP_NO_CONTENT;
        } catch (IOException e) {
            System.err.println("[ERROR] DELETE " + uri + " - " + e.getMessage());
            throw e;
        } finally {
            conn.disconnect();
        }
    }

    public static void printApiInfo() {
        
    }
}

