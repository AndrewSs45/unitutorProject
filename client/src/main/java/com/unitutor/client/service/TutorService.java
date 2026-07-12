package com.unitutor.client.service;

import com.unitutor.client.model.Tutor;
import com.unitutor.client.repository.TutorRepository;
import java.util.List;
import java.util.Collections;

public class TutorService {
    private TutorRepository repository;

    public TutorService() {
        this.repository = new TutorRepository();
    }

    public TutorService(TutorRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("TutorRepository cannot be null");
        }
        this.repository = repository;
    }

    public Tutor findById(int id) {
        if (id <= 0) return null;
        return repository.findById(id);
    }

    public List<Tutor> findAll() {
        List<Tutor> result = repository.findAll();
        return result != null ? result : Collections.emptyList();
    }

    public List<Tutor> listTutors() {
        return findAll();
    }

    public void save(Tutor tutor) {
        if (tutor != null) {
            repository.save(tutor);
        }
    }

    public void update(Tutor tutor) {
        if (tutor != null && tutor.getId() > 0) {
            repository.update(tutor);
        }
    }

    public void delete(int id) {
        if (id > 0) {
            repository.delete(id);
        }
    }
}
