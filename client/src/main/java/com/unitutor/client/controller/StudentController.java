package com.unitutor.client.controller;

import java.time.LocalDate;
import java.util.List;
import com.unitutor.client.model.Feedback;
import com.unitutor.client.model.Student;
import com.unitutor.client.model.Tutoring;
import com.unitutor.client.repository.FeedbackRepository;
import com.unitutor.client.repository.TutoringRepository;
import com.unitutor.client.service.FeedbackService;
import com.unitutor.client.service.TutoringService;
import com.unitutor.client.service.TutoringAssignmentService;

public class StudentController {
    private Student currentUser;
    private TutoringService tutoringService;
    private FeedbackService feedbackService;
    private TutoringAssignmentService assignmentService;

    public StudentController(Student student) {
        if (student == null || student.getId() <= 0) {
            throw new IllegalArgumentException("Student must be valid and authenticated");
        }
        this.currentUser = student;
        this.tutoringService = new TutoringService(new TutoringRepository());
        this.feedbackService = new FeedbackService(new FeedbackRepository());
        this.assignmentService = new TutoringAssignmentService();
    }

    public boolean scheduleTutoring(int tutorId, String subject) {
        if (tutorId <= 0 || subject == null || subject.trim().isEmpty()) {
            System.err.println("Error: Invalid tutoring parameters");
            return false;
        }

        try {
            Tutoring tutoring = new Tutoring(currentUser.getId(), tutorId, 
                    subject.trim(), "scheduled");
            tutoringService.createTutoring(tutoring);
            return tutoring.getId() > 0;
        } catch (Exception e) {
            System.err.println("Error scheduling tutoring: " + e.getMessage());
            return false;
        }
    }

    public List<Tutoring> getMyTutorings() {
        return tutoringService.getTutoringsByStudent(currentUser.getId());
    }

    public boolean cancelTutoring(int tutoringId) {
        if (tutoringId <= 0) {
            System.err.println("Error: Invalid tutoring ID");
            return false;
        }

        try {
            tutoringService.cancelTutoring(tutoringId);
            return true;
        } catch (Exception e) {
            System.err.println("Error cancelling tutoring: " + e.getMessage());
            return false;
        }
    }

    public boolean leaveFeedback(int tutorId, int rating, String comment) {
        if (tutorId <= 0 || rating < 1 || rating > 5 || 
                comment == null || comment.trim().isEmpty()) {
            System.err.println("Error: Invalid feedback parameters");
            return false;
        }

        try {
            Feedback feedback = new Feedback(currentUser.getId(), tutorId, 
                    rating, comment.trim());
            feedbackService.saveFeedback(feedback);
            return feedback.getId() > 0;
        } catch (Exception e) {
            System.err.println("Error leaving feedback: " + e.getMessage());
            return false;
        }
    }

    public boolean leaveFeedbackForTutoring(int tutoriaId, int rating, String comment) {
        if (tutoriaId <= 0 || rating < 1 || rating > 5 || 
                comment == null || comment.trim().isEmpty()) {
            System.err.println("Error: Invalid feedback parameters");
            return false;
        }

        try {
            feedbackService.saveFeedbackForTutoring(tutoriaId, rating, comment.trim());
            return true;
        } catch (Exception e) {
            System.err.println("Error leaving feedback: " + e.getMessage());
            return false;
        }
    }

    public void showTutorAvailability(int tutorId) {
        System.out.println("(Fetching tutor availability from database...)");
    }

    public boolean scheduleTutoringAuto(int tutorId, int materiaId) {
        if (tutorId <= 0 || materiaId <= 0) {
            System.err.println("Error: Invalid tutor or materia ID");
            return false;
        }

        try {
            LocalDate today = LocalDate.now();
            LocalDate nextDay = today.plusDays(1); 
            
            Tutoring tutoring = new Tutoring(
                currentUser.getId(),
                tutorId,
                materiaId,
                "scheduled",
                nextDay.toString(),
                "09:00"
            );
            tutoringService.createTutoring(tutoring);
            return true;
        } catch (Exception e) {
            System.err.println("Error scheduling tutoring: " + e.getMessage());
            return false;
        }
    }

    public boolean scheduleWithAutoAssignment(int materiaId, String preferredDayOfWeek, String preferredTime) {
        if (materiaId <= 0 || preferredDayOfWeek == null || preferredTime == null) {
            System.err.println("Error: Invalid parameters for automatic assignment");
            return false;
        }

        try {
            Tutoring tutoring = assignmentService.assignAvailableTutor(
                    currentUser.getId(), materiaId, preferredDayOfWeek, preferredTime);
            
            return tutoring != null && tutoring.getId() > 0;
        } catch (Exception e) {
            System.err.println("Error in automatic assignment: " + e.getMessage());
            return false;
        }
    }

    public boolean scheduleTutoringBySubject(String subjectName) {
        if (subjectName == null || subjectName.trim().isEmpty()) {
            return false;
        }

        try {
            List<Tutoring> availableTutorings = tutoringService.searchBySubject(subjectName);
            
            if (availableTutorings == null || availableTutorings.isEmpty()) {
                return false;
            }

            Tutoring selectedTutoring = availableTutorings.get(0);
            selectedTutoring.setEstudiante_id(currentUser.getId());
            tutoringService.createTutoring(selectedTutoring);
            return true;
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            return false;
        }
    }

    public Student getCurrentUser() {
        return currentUser;
    }
}
