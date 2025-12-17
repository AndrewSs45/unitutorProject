package unitutor.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class JsonParser {

    public static String toJson(Object obj) {
        if (obj == null)
            return "null";

        StringBuilder json = new StringBuilder("{");
        Field[] fields = obj.getClass().getDeclaredFields();

        for (int i = 0; i < fields.length; i++) {
            Field field = fields[i];
            field.setAccessible(true);

            try {
                Object value = field.get(obj);
                String fieldName = field.getName();

                json.append("\"").append(fieldName).append("\":");

                if (value == null) {
                    json.append("null");
                } else if (value instanceof String) {
                    json.append("\"").append(escapeJson(value.toString())).append("\"");
                } else if (value instanceof Integer || value instanceof Double || value instanceof Boolean) {
                    json.append(value);
                } else {
                    json.append("\"").append(value).append("\"");
                }

                if (i < fields.length - 1) {
                    json.append(",");
                }
            } catch (IllegalAccessException e) {
                System.err.println(" Warning: Cannot access field: " + field.getName());
                System.err.println("  Cause: " + e.getMessage());
            }
        }

        json.append("}");
        return json.toString();
    }

    public static <T> T fromJson(String json, Class<T> clazz) {
        if (json == null || json.isEmpty())
            return null;

        try {
            T obj = clazz.getDeclaredConstructor().newInstance();

            Pattern pattern = Pattern.compile("\"([^\"]+)\":([^,}]+)");
            Matcher matcher = pattern.matcher(json);

            while (matcher.find()) {
                String key = matcher.group(1);
                String value = matcher.group(2).trim();

                if (value.startsWith("\"") && value.endsWith("\"")) {
                    value = value.substring(1, value.length() - 1);
                }

                setFieldValue(obj, key, value);
            }

            return obj;
        } catch (Exception e) {
            System.err.println("Error parsing JSON: " + e.getMessage());
            return null;
        }
    }

    public static <T> List<T> fromJsonArray(String json, Class<T> clazz) {
        List<T> list = new ArrayList<>();
        if (json == null || json.isEmpty())
            return list;

        String content = json.trim();
        if (content.startsWith("[") && content.endsWith("]")) {
            content = content.substring(1, content.length() - 1);
        }

        int braceCount = 0;
        int start = 0;

        for (int i = 0; i < content.length(); i++) {
            if (content.charAt(i) == '{') {
                braceCount++;
            } else if (content.charAt(i) == '}') {
                braceCount--;
                if (braceCount == 0) {
                    String obj = content.substring(start, i + 1);
                    T parsed = fromJson(obj, clazz);
                    if (parsed != null)
                        list.add(parsed);
                    start = i + 2;
                }
            }
        }

        return list;
    }

    private static <T> void setFieldValue(T obj, String fieldName, String value) {
        try {
            Field field = obj.getClass().getDeclaredField(fieldName);
            assignValue(field, obj, value);

        } catch (NoSuchFieldException e) {
            String javaFieldName = fieldName.replace("-", "_");

            if (!javaFieldName.equals(fieldName)) {
                try {
                    Field field = obj.getClass().getDeclaredField(javaFieldName);
                    assignValue(field, obj, value);
                    return;
                } catch (NoSuchFieldException e2) {
                    
                }
            }

            try {
                Field field = obj.getClass().getSuperclass().getDeclaredField(fieldName);
                assignValue(field, obj, value);

            } catch (NoSuchFieldException e2) {
                
            }
        }
    }

    private static void assignValue(Field field, Object obj, String value) {
        try {
            field.setAccessible(true);

            if (field.getType() == int.class || field.getType() == Integer.class) {
                field.set(obj, Integer.parseInt(value));
            } else if (field.getType() == double.class || field.getType() == Double.class) {
                field.set(obj, Double.parseDouble(value));
            } else if (field.getType() == boolean.class || field.getType() == Boolean.class) {
                field.set(obj, Boolean.parseBoolean(value));
            } else {
                field.set(obj, value);
            }
        } catch (IllegalAccessException e) {
            System.err.println("âœ— Access error in field: " + field.getName());
            System.err.println("  Details: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.err.println("âœ— Conversion error in field: " + field.getName());
            System.err.println("  Invalid value: '" + value + "'");
            System.err.println("  Expected: " + field.getType().getSimpleName());
        }
    }

    private static String escapeJson(String value) {
        return value.replace("\\", "\\\\")
                .replace("\"", "\\\"")
                .replace("\n", "\\n")
                .replace("\r", "\\r")
                .replace("\t", "\\t");
    }
}

