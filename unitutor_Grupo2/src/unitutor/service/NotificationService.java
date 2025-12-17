package unitutor.service;

import unitutor.model.Tutoring;
import java.time.LocalDateTime;


public class NotificationService {

    
    public static String notifyTutoringScheduled(int studentId, int tutorId, Tutoring tutoring) {
        String message = String.format(
            "âœ“ NOTIFICATION: Tutoring scheduled successfully!\n" +
            "  Student ID: %d\n" +
            "  Tutor ID: %d\n" +
            "  Subject ID: %d\n" +
            "  Date: %s\n" +
            "  Time: %s\n" +
            "  Status: %s\n" +
            "  Tutoring ID: %d",
            studentId, tutorId, tutoring.getMateria_id(), 
            tutoring.getFecha(), tutoring.getHora(), 
            tutoring.getStatus(), tutoring.getId()
        );
        
        System.out.println(message);
        logNotification("SCHEDULED", studentId, tutoring.getId());
        return message;
    }

    
    public static String notifyTutoringCanceled(int studentId, int tutoriaId, String reason) {
        String message = String.format(
            "âœ— NOTIFICATION: Tutoring canceled\n" +
            "  Student ID: %d\n" +
            "  Tutoria ID: %d\n" +
            "  Reason: %s\n" +
            "  Time: %s",
            studentId, tutoriaId, 
            (reason != null && !reason.isEmpty() ? reason : "No reason provided"),
            LocalDateTime.now()
        );
        
        System.out.println(message);
        logNotification("CANCELED", studentId, tutoriaId);
        return message;
    }

    
    public static String notifyTutoringReminder(int studentId, int tutoriaId, int hoursUntilStart) {
        String message = String.format(
            "â° REMINDER: Tutoring session starting in %d hours\n" +
            "  Student ID: %d\n" +
            "  Tutoria ID: %d\n" +
            "  Please be ready on time!",
            hoursUntilStart, studentId, tutoriaId
        );
        
        System.out.println(message);
        logNotification("REMINDER", studentId, tutoriaId);
        return message;
    }

    
    public static String notifyTutorNewSession(int tutorId, int studentId, Tutoring tutoring) {
        String message = String.format(
            "âœ“ NOTIFICATION: New tutoring session assigned!\n" +
            "  Tutor ID: %d\n" +
            "  Student ID: %d\n" +
            "  Subject ID: %d\n" +
            "  Date: %s\n" +
            "  Time: %s\n" +
            "  Tutoring ID: %d",
            tutorId, studentId, tutoring.getMateria_id(),
            tutoring.getFecha(), tutoring.getHora(),
            tutoring.getId()
        );
        
        System.out.println(message);
        logNotification("NEW_SESSION", tutorId, tutoring.getId());
        return message;
    }

    
    private static void logNotification(String type, int userId, int tutoringId) {
        System.out.println(String.format(
            "[NOTIFICATION_LOG] [%s] User: %d | Tutoring: %d | Time: %s",
            type, userId, tutoringId, LocalDateTime.now()
        ));
    }

    
    public static String notifyFeedbackSubmitted(int studentId, int tutorId, int rating) {
        String message = String.format(
            "âœ“ Feedback submitted successfully!\n" +
            "  Your rating: %d/5 stars\n" +
            "  Tutor ID: %d\n" +
            "  Thank you for your review!",
            rating, tutorId
        );
        
        System.out.println(message);
        logNotification("FEEDBACK", studentId, tutorId);
        return message;
    }
}

