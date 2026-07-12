package com.unitutor.client.controller;

import com.unitutor.client.model.Student;
import com.unitutor.client.model.Tutor;
import com.unitutor.client.repository.StudentRepository;
import com.unitutor.client.repository.TutorRepository;
import com.unitutor.client.service.TutorAuthService;

public class AuthController {
    private TutorAuthService tutorAuthService;
    private StudentRepository studentRepository;

    public AuthController(StudentRepository studentRepository, TutorRepository tutorRepository) {
        if (studentRepository == null) {
            throw new IllegalArgumentException("StudentRepository cannot be null");
        }
        if (tutorRepository == null) {
            throw new IllegalArgumentException("TutorRepository cannot be null");
        }

        this.tutorAuthService = new TutorAuthService(tutorRepository);
        this.studentRepository = studentRepository;
    }

    public Student loginStudent(int studentId) {
        if (studentId <= 0) {
            System.err.println("Error: Invalid student ID");
            return null;
        }
        return studentRepository.findById(studentId);
    }

    public Tutor loginTutor(int tutorId) {
        if (tutorId <= 0) {
            System.err.println("Error: Invalid tutor ID");
            return null;
        }
        return tutorAuthService.loginByID(tutorId);
    }
}
