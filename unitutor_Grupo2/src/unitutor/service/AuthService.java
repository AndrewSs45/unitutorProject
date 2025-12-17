package unitutor.service;

import unitutor.model.Tutor;
import unitutor.repository.TutorRepository;

public class AuthService {
    private TutorRepository repository;

    public AuthService(TutorRepository repository) {
        this.repository = repository;
    }

    public Tutor loginTutor(int tutorId) {
        Tutor tutor = repository.findById(tutorId);
        if (tutor != null) {
            System.out.println("Welcome, " + tutor.getName() + "!");
        } else {
            System.out.println("Tutor not found.");
        }
        return tutor;
    }
}

