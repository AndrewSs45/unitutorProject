package com.unitutor.client.service;

import com.unitutor.client.model.Subject;
import com.unitutor.client.repository.SubjectRepository;
import java.util.List;
import java.util.Collections;

public class SubjectService {
    private SubjectRepository repository;

    public SubjectService() {
        this.repository = new SubjectRepository();
    }

    public SubjectService(SubjectRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("SubjectRepository cannot be null");
        }
        this.repository = repository;
    }

    public boolean createSubject(String name, String description) {
        if (name == null || name.trim().isEmpty()) {
            System.err.println("Error: Subject name cannot be empty");
            return false;
        }

        try {
            Subject subject = new Subject(name.trim(), 
                    description != null ? description.trim() : "");
            repository.save(subject);
            return subject.getId() > 0;
        } catch (Exception e) {
            System.err.println("Error creating subject: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteSubject(int subjectId) {
        if (subjectId <= 0) {
            System.err.println("Error: Invalid subject ID");
            return false;
        }

        try {
            repository.delete(subjectId);
            return true;
        } catch (Exception e) {
            System.err.println("Error deleting subject: " + e.getMessage());
            return false;
        }
    }

    public Subject findById(int id) {
        if (id <= 0) return null;
        return repository.findById(id);
    }

    public List<Subject> findAll() {
        List<Subject> result = repository.findAll();
        return result != null ? result : Collections.emptyList();
    }

    public void save(Subject subject) {
        if (subject != null) {
            repository.save(subject);
        }
    }

    public void update(Subject subject) {
        if (subject != null && subject.getId() > 0) {
            repository.update(subject);
        }
    }
}
