package com.unitutor.client.service;

import com.unitutor.client.model.Tutor;
import com.unitutor.client.repository.TutorRepository;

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
