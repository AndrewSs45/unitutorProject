package unitutor.service;

import unitutor.model.Tutoring;
import unitutor.model.Tutor;
import unitutor.repository.TutorRepository;
import java.util.ArrayList;
import java.util.List;

public class UserService {

    private final TutoringService tutoringService;
    private TutorRepository tutorRepository;

    public UserService(TutoringService tutoringService, TutorRepository tutorRepository) {
        this.tutoringService = tutoringService;
        this.tutorRepository = tutorRepository;
    }

    
    public List<String> getAvailableHours(String tutorId, String day) {

        List<String> allHours = new ArrayList<>();
        
        for (int h = 9; h <= 16; h++) {
            allHours.add(String.format("%02d:00", h));
        }

        
        int tutorIdAsInt;
        try {
            tutorIdAsInt = Integer.parseInt(tutorId);
        } catch (NumberFormatException e) {
            System.err.println("Error: ID de tutor invÃ¡lido - " + tutorId);
            return new ArrayList<>(); 
        }

        
        List<Tutoring> tutorings = tutoringService.getTutoringsByTutor(tutorIdAsInt);

        
        List<String> availableHours = getStrings(day, tutorings, allHours);

        return availableHours;
    }

    
    private static List<String> getStrings(String day, List<Tutoring> tutorings, List<String> allHours) {
        List<String> occupiedHours = new ArrayList<>();

        
        for (Tutoring t : tutorings) {
            if (t.getDate() != null && t.getDate().startsWith(day)) {
                String[] parts = t.getDate().split(" ");
                
                if (parts.length == 2) {
                    occupiedHours.add(parts[1]);
                }
            }
        }

        
        List<String> availableHours = new ArrayList<>();
        for (String hour : allHours) {
            if (!occupiedHours.contains(hour)) {
                availableHours.add(hour);
            }
        }
        return availableHours;
    }

    public void viewAvailableSlots(int studentId) {
        List<Tutor> tutors = tutorRepository.getAvailableSlots();
        System.out.println("========== Available Tutors ==========");
        for (Tutor tutor : tutors) {
            System.out.println("ID: " + tutor.getId() + " | Name: " + tutor.getName());
        }
    }
}

