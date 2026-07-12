package com.unitutor.client.controller;

import com.unitutor.client.model.Tutor;
import com.unitutor.client.model.Availability;
import com.unitutor.client.model.Tutoring;
import com.unitutor.client.service.AvailabilityService;
import com.unitutor.client.service.SubjectService;
import com.unitutor.client.service.TutoringService;
import com.unitutor.client.repository.AvailabilityRepository;
import com.unitutor.client.repository.TutoringRepository;
import java.util.List;

public class TutorController {
    private Tutor currentUser;
    private AvailabilityService availabilityService;
    private SubjectService subjectService;
    private TutoringService tutoringService;

    public TutorController(Tutor tutor) {
        if (tutor == null) {
            throw new IllegalArgumentException("Tutor cannot be null");
        }
        if (tutor.getId() <= 0) {
            throw new IllegalArgumentException("Tutor ID must be positive");
        }

        this.currentUser = tutor;
        this.availabilityService = new AvailabilityService(new AvailabilityRepository());
        this.subjectService = new SubjectService();
        this.tutoringService = new TutoringService(new TutoringRepository());
    }

    public boolean registerAvailability(String day, String startTime, String endTime) {
        if (day == null || day.trim().isEmpty() ||
                startTime == null || startTime.trim().isEmpty() ||
                endTime == null || endTime.trim().isEmpty()) {
            return false;
        }

        return availabilityService.createAvailability(currentUser.getId(), day.trim(),
                startTime.trim(), endTime.trim());
    }

    public List<Availability> getMyAvailability() {
        return availabilityService.getAvailabilityByTutor(currentUser.getId());
    }

    public boolean removeAvailability(int availabilityId) {
        if (availabilityId <= 0) {
            return false;
        }
        availabilityService.delete(availabilityId);
        return true;
    }

    public boolean addSubject(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            return false;
        }
        return subjectService.createSubject(name, description);
    }

    public boolean removeSubject(int subjectId) {
        if (subjectId <= 0) {
            return false;
        }
        return subjectService.deleteSubject(subjectId);
    }

    public List<Tutoring> getAssignedTutorings() {
        return tutoringService.getTutoringsByTutor(currentUser.getId());
    }

    public boolean markTutoringCompleted(int tutoringId) {
        if (tutoringId <= 0) {
            return false;
        }
        return tutoringService.markCompleted(tutoringId);
    }

    public boolean createTutoring(int studentId, int materiaId, String fecha, String hora) {
        if (studentId <= 0 || materiaId <= 0 || fecha == null || hora == null) {
            return false;
        }
        Tutoring tutoring = new Tutoring(studentId, currentUser.getId(), materiaId, "agendada", fecha, hora);
        tutoringService.createTutoring(tutoring);
        return true;
    }

    public Tutor getCurrentUser() {
        return currentUser;
    }
}
