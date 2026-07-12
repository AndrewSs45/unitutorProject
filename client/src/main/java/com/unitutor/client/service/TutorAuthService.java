package com.unitutor.client.service;

import com.unitutor.client.model.Tutor;
import com.unitutor.client.repository.TutorRepository;
import com.unitutor.client.data.impl.ApiClient;
import com.unitutor.client.util.JsonParser;
import java.io.IOException;

public class TutorAuthService {
    private TutorRepository repository;

    public TutorAuthService(TutorRepository repository) {
        this.repository = repository;
    }

    public Tutor loginByID(int tutorId) {
        Tutor tutor = repository.findById(tutorId);

        if (tutor == null) {
            try {
                String response = ApiClient.get("/api/tutores?id=" + tutorId);
                if (response != null && !response.isEmpty()) {
                    tutor = JsonParser.fromJson(response, Tutor.class);
                }
            } catch (IOException e) {
                System.err.println("Error directo con ApiClient: " + e.getMessage());
            }
        }

        return tutor;
    }

    public void displayWelcomeMessage(Tutor tutor) {
        if (tutor != null) {
            System.out.println("Welcome, " + tutor.getNombre() + "!");
        } else {
            System.out.println("User not found.");
        }
    }
}
