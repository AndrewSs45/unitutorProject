package unitutor.util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.regex.Pattern;


public class DataValidator {

    private static final Pattern EMAIL_PATTERN = 
        Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    private static final Pattern PHONE_PATTERN = 
        Pattern.compile("^[0-9\\s\\-\\+\\(\\)]+$");
    
    private static final DateTimeFormatter DATE_FORMATTER = 
        DateTimeFormatter.ofPattern("yyyy-MM-dd");
    
    private static final DateTimeFormatter TIME_FORMATTER = 
        DateTimeFormatter.ofPattern("HH:mm");

    
    public static boolean isValidStudentId(int studentId) {
        return studentId > 0;
    }

    
    public static boolean isValidTutorId(int tutorId) {
        return tutorId > 0;
    }

    
    public static boolean isValidMateriaId(int materiaId) {
        return materiaId > 0;
    }

    
    public static boolean isValidEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        return EMAIL_PATTERN.matcher(email).matches() && email.length() <= 100;
    }

    
    public static boolean isValidPhone(String phone) {
        if (phone == null || phone.trim().isEmpty()) {
            return false;
        }
        return PHONE_PATTERN.matcher(phone).matches() && phone.length() <= 20;
    }

    
    public static boolean isValidDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return false;
        }
        
        try {
            LocalDate.parse(dateStr, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    
    public static boolean isDateNotPast(String dateStr) {
        if (!isValidDate(dateStr)) {
            return false;
        }
        
        try {
            LocalDate date = LocalDate.parse(dateStr, DATE_FORMATTER);
            return !date.isBefore(LocalDate.now());
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    
    public static boolean isValidTime(String timeStr) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return false;
        }
        
        try {
            LocalTime.parse(timeStr, TIME_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    
    public static boolean isValidTimeRange(String startTimeStr, String endTimeStr) {
        if (!isValidTime(startTimeStr) || !isValidTime(endTimeStr)) {
            return false;
        }
        
        try {
            LocalTime startTime = LocalTime.parse(startTimeStr, TIME_FORMATTER);
            LocalTime endTime = LocalTime.parse(endTimeStr, TIME_FORMATTER);
            return startTime.isBefore(endTime);
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    
    public static boolean isValidRating(int rating) {
        return rating >= 1 && rating <= 5;
    }

    
    public static boolean isValidFeedbackComment(String comment) {
        if (comment == null || comment.trim().isEmpty()) {
            return false;
        }
        return comment.length() <= 500;
    }

    
    public static boolean isValidName(String name) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return name.length() <= 100 && name.matches("^[a-zA-Z0-9\\s\\-Ã¡Ã©Ã­Ã³ÃºÃ Ã¨Ã¬Ã²Ã¹Ã¤Ã«Ã¯Ã¶Ã¼Ã±]*$");
    }

    
    public static boolean isValidDescription(String description) {
        if (description == null) {
            return true; 
        }
        return description.length() <= 500;
    }

    
    public static boolean isValidTutoringEstado(String estado) {
        if (estado == null) {
            return false;
        }
        String upper = estado.toUpperCase();
        return upper.equals("AGENDADA") || upper.equals("CONCLUIDA") || upper.equals("CANCELADA");
    }

    
    public static boolean isValidDayOfWeek(String dayOfWeek) {
        if (dayOfWeek == null || dayOfWeek.trim().isEmpty()) {
            return false;
        }
        
        String day = dayOfWeek.trim().toLowerCase();
        return day.matches("^(monday|tuesday|wednesday|thursday|friday|saturday|sunday|" +
                          "lunes|martes|miÃ©rcoles|miercoles|jueves|viernes|sÃ¡bado|sabado|domingo)$");
    }

    
    public static String getValidationError(String fieldName, String reason) {
        return " Invalid " + fieldName + ": " + reason;
    }

    
    public static void logValidationError(String message) {
        System.err.println(message);
    }
}

