package unitutor.Controller;

import unitutor.model.Student;
import unitutor.model.Tutor;
import unitutor.repository.StudentRepository;
import unitutor.repository.TutorRepository;
import unitutor.service.TutorAuthService;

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

