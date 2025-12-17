package unitutor.service;

import unitutor.model.Student;
import unitutor.repository.StudentRepository;
import java.util.List;
import java.util.Collections;

public class StudentService {
    private StudentRepository repository;

    public StudentService() {
        this.repository = new StudentRepository();
    }

    public StudentService(StudentRepository repository) {
        if (repository == null) {
            throw new IllegalArgumentException("StudentRepository cannot be null");
        }
        this.repository = repository;
    }

    public Student findById(int id) {
        if (id <= 0) return null;
        return repository.findById(id);
    }

    public List<Student> findAll() {
        List<Student> result = repository.findAll();
        return result != null ? result : Collections.emptyList();
    }

    public void save(Student student) {
        if (student != null && student.getNombre() != null) {
            repository.save(student);
        }
    }

    public void update(Student student) {
        if (student != null && student.getId() > 0) {
            repository.update(student);
        }
    }

    public void delete(int id) {
        if (id > 0) {
            repository.delete(id);
        }
    }
}

