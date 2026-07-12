package com.unitutor.client.service;

import com.unitutor.client.model.Availability;
import com.unitutor.client.repository.AvailabilityRepository;
import java.util.List;
import java.util.Collections;

public class AvailabilityService {
    private AvailabilityRepository repository;

    public AvailabilityService() {
        this.repository = new AvailabilityRepository();
    }

    public AvailabilityService(AvailabilityRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("AvailabilityRepository cannot be null");
        }
        this.repository = repository;
    }

    public Availability findById(int id) {
        if (id <= 0) return null;
        return repository.findById(id);
    }

    public List<Availability> findByTutorId(int tutorId) {
        if (tutorId <= 0) {
            return Collections.emptyList();
        }
        return repository.findByTutorId(tutorId);
    }

    public List<Availability> getAvailabilityByTutor(int tutorId) {
        return findByTutorId(tutorId);
    }

    public List<Availability> findAll() {
        List<Availability> result = repository.findAll();
        return result != null ? result : Collections.emptyList();
    }

    public void save(Availability availability) {
        if (availability != null) {
            repository.save(availability);
        }
    }

    public void update(Availability availability) {
        if (availability != null && availability.getId() > 0) {
            repository.update(availability);
        }
    }

    public void delete(int id) {
        if (id > 0) {
            repository.delete(id);
        }
    }

    public boolean createAvailability(int tutorId, String day, String startTime, String endTime) {
        if (tutorId <= 0 || day == null || startTime == null || endTime == null) {
            return false;
        }
        
        Availability availability = new Availability(tutorId, day, startTime, endTime);
        try {
            repository.save(availability);
            return true;
        } catch (Exception e) {
            System.err.println("Error creating availability: " + e.getMessage());
            return false;
        }
    }
}
