package com.unitutor.client.service;

import com.unitutor.client.model.Tutoring;
import com.unitutor.client.repository.TutoringRepository;
import java.util.List;
import java.util.Collections;

public class TutoringService {
    private TutoringRepository repository;

    public TutoringService() {
        this.repository = new TutoringRepository();
    }

    public TutoringService(TutoringRepository repository) {
        this.repository = repository;
    }

    public void createTutoring(Tutoring tutoring) {
        if (tutoring != null && tutoring.getEstudiante_id() > 0 && tutoring.getTutor_id() > 0) {
            repository.save(tutoring);
        } else {
            System.err.println("Error: Invalid tutoring data");
        }
    }

    public void cancelTutoring(int tutoringId) {
        if (tutoringId <= 0)
            return;

        Tutoring tutoring = repository.findById(tutoringId);
        if (tutoring != null) {
            tutoring.setStatus("Cancelada");
            repository.update(tutoring);
        }
    }

    public List<Tutoring> getTutoringsByTutor(int tutorId) {
        if (tutorId <= 0)
            return Collections.emptyList();

        List<Tutoring> tutorings = repository.findByTutorId(tutorId);
        return tutorings != null ? tutorings : Collections.emptyList();
    }

    public List<Tutoring> getTutoringsByStudent(int studentId) {
        if (studentId <= 0)
            return Collections.emptyList();

        List<Tutoring> tutorings = repository.findByStudentId(studentId);
        return tutorings != null ? tutorings : Collections.emptyList();
    }

    public boolean markCompleted(int tutoringId) {
        if (tutoringId <= 0)
            return false;

        Tutoring tutoring = repository.findById(tutoringId);
        if (tutoring != null) {
            tutoring.setStatus("completed");
            repository.update(tutoring);
            return true;
        }
        return false;
    }

    public List<Tutoring> displayTutorTutorings(int tutorId) {
        return getTutoringsByTutor(tutorId);
    }

    public List<Tutoring> searchBySubject(String subjectName) {
        if (subjectName == null || subjectName.trim().isEmpty()) {
            return Collections.emptyList();
        }

        try {
            List<Tutoring> allTutorings = repository.findAll();
            if (allTutorings == null) {
                return Collections.emptyList();
            }

            List<Tutoring> results = new java.util.ArrayList<>();
            for (Tutoring t : allTutorings) {
                if (t.getSubject() != null && 
                    t.getSubject().toLowerCase().contains(subjectName.toLowerCase()) &&
                    "agendada".equals(t.getStatus())) {
                    results.add(t);
                }
            }
            return results;
        } catch (Exception e) {
            System.err.println("Error searching tutorings: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}
