package com.unitutor.client.ui;

import java.util.Scanner;
import com.unitutor.client.controller.AuthController;
import com.unitutor.client.controller.StudentController;
import com.unitutor.client.controller.TutorController;
import com.unitutor.client.model.Student;
import com.unitutor.client.model.Tutor;
import com.unitutor.client.repository.StudentRepository;
import com.unitutor.client.repository.TutorRepository;
import com.unitutor.client.service.TutorService;

public class Menus {
    private StudentRepository studentRepository;
    private TutorRepository tutorRepository;
    private TutorService tutorService;
    private AuthController authController;
    private Scanner scanner;

    public Menus() {
        this.studentRepository = new StudentRepository();
        this.tutorRepository = new TutorRepository();
        this.tutorService = new TutorService(tutorRepository);
        this.authController = new AuthController(studentRepository, tutorRepository);
        this.scanner = new Scanner(System.in);
    }

    public void showMainMenu() {
        boolean exit = false;
        while (!exit) {
            System.out.println("\n========== UniTutor ==========");
            System.out.println("1. Login as Tutor");
            System.out.println("2. Login as Student");
            System.out.println("3. Exit");
            System.out.print("Select an option: ");

            int option = getIntInput();
            scanner.nextLine();

            switch (option) {
                case 1:
                    loginTutorMenu();
                    break;
                case 2:
                    loginStudentMenu();
                    break;
                case 3:
                    exit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
        scanner.close();
    }

    private int getIntInput() {
        try {
            return scanner.nextInt();
        } catch (Exception e) {
            scanner.nextLine();
            System.err.println("Error: Please enter a valid number");
            return -1;
        }
    }

    private void loginTutorMenu() {
        System.out.println("\n========== Tutor Login ==========");
        System.out.print("Enter your tutor ID: ");
        int tutorId = scanner.nextInt();
        scanner.nextLine();

        Tutor tutor = authController.loginTutor(tutorId);
        if (tutor != null) {
            System.out.println("Welcome, " + tutor.getName() + "!");
            showTutorMenu(new TutorController(tutor));
        } else {
            System.out.println("Tutor not found.");
        }
    }

    private void loginStudentMenu() {
        System.out.println("\n========== Student Login ==========");
        System.out.print("Enter your student ID: ");
        int studentId = scanner.nextInt();
        scanner.nextLine();

        Student student = authController.loginStudent(studentId);
        if (student != null) {
            System.out.println("Welcome, " + student.getName() + "!");
            showStudentMenu(new StudentController(student));
        } else {
            System.out.println("Student not found.");
        }
    }

    private void showTutorMenu(TutorController controller) {
        boolean active = true;
        while (active) {
            System.out.println("\n========== Tutor Menu ==========");
            System.out.println("1. Add Subject");
            System.out.println("2. Remove Subject");
            System.out.println("3. Create Tutoring");
            System.out.println("4. Review Registered Tutorings");
            System.out.println("5. Register Availability");
            System.out.println("6. View Availability");
            System.out.println("7. Remove Availability");
            System.out.println("8. Exit");
            System.out.print("Select an option: ");

            int option = getIntInput();
            scanner.nextLine();

            switch (option) {
                case 1:
                    addSubject(controller);
                    break;
                case 2:
                    removeSubject(controller);
                    break;
                case 3:
                    createTutoringAsTutor(controller);
                    break;
                case 4:
                    reviewRegisteredTutoringsTutor(controller);
                    break;
                case 5:
                    registerAvailability(controller);
                    break;
                case 6:
                    viewAvailability(controller);
                    break;
                case 7:
                    removeAvailability(controller);
                    break;
                case 8:
                    active = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private void addSubject(TutorController controller) {
        System.out.println("\n========== Add Subject ==========");
        System.out.print("Enter subject name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Enter subject description: ");
        String description = scanner.nextLine().trim();

        if (controller.addSubject(name, description)) {
            System.out.println(" Subject added successfully");
        } else {
            System.out.println(" Error adding subject");
        }
    }

    private void removeSubject(TutorController controller) {
        System.out.println("\n========== Remove Subject ==========");
        System.out.print("Enter subject ID to remove: ");
        int subjectId = scanner.nextInt();
        scanner.nextLine();

        if (controller.removeSubject(subjectId)) {
            System.out.println(" Subject removed successfully");
        } else {
            System.out.println(" Error removing subject");
        }
    }

    private void reviewRegisteredTutoringsTutor(TutorController controller) {
        System.out.println("\n========== Review Registered Tutorings ==========");
        var tutorings = controller.getAssignedTutorings();
        if (tutorings == null || tutorings.isEmpty()) {
            System.out.println("No tutorings registered");
        } else {
            for (int i = 0; i < tutorings.size(); i++) {
                var t = tutorings.get(i);
                System.out.println((i+1) + ". ID: " + t.getId() + 
                        " | Subject: " + t.getSubject() +
                        " | Student ID: " + t.getEstudiante_id() +
                        " | Status: " + t.getStatus() + 
                        " | Date: " + t.getFecha() + 
                        " | Time: " + t.getHora());
            }
        }
    }

    private void removeAvailability(TutorController controller) {
        System.out.println("\n========== Remove Availability ==========");
        System.out.print("Enter availability ID to remove: ");
        int availabilityId = scanner.nextInt();
        scanner.nextLine();

        if (controller.removeAvailability(availabilityId)) {
            System.out.println("Availability removed");
        } else {
            System.out.println("Error removing availability");
        }
    }

    private void createTutoringAsTutor(TutorController controller) {
        System.out.println("\n========== Create Tutoring ==========");
        System.out.print("Enter student ID: ");
        int studentId = scanner.nextInt();
        System.out.print("Enter materia ID: ");
        int materiaId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter date (YYYY-MM-DD): ");
        String fecha = scanner.nextLine();
        System.out.print("Enter time (HH:mm): ");
        String hora = scanner.nextLine();

        if (controller.createTutoring(studentId, materiaId, fecha, hora)) {
            System.out.println("Tutoring created successfully");
        } else {
            System.out.println("Error creating tutoring");
        }
    }

    private void registerAvailability(TutorController controller) {
        System.out.println("\n========== Register Availability ==========");
        System.out.print("Enter the day of week (e.g., Monday): ");
        String day = scanner.nextLine();
        System.out.print("Enter start time (HH:mm): ");
        String startTime = scanner.nextLine();
        System.out.print("Enter end time (HH:mm): ");
        String endTime = scanner.nextLine();

        if (controller.registerAvailability(day, startTime, endTime)) {
            System.out.println("Availability registered");
        } else {
            System.out.println("Error registering availability");
        }
    }

    private void viewAvailability(TutorController controller) {
        System.out.println("\n========== Your Availability ==========");
        var availabilities = controller.getMyAvailability();
        if (availabilities.isEmpty()) {
            System.out.println("No availability registered");
        } else {
            availabilities.forEach(
                    a -> System.out.println(a.getId() + "\t" + a.getTutor_id() + "\t" + 
                            a.getDia_semana() + "\t" + a.getHora_inicio() + "\t" + a.getHora_fin()));
        }
    }

    private void viewAssignedTutorings(TutorController controller) {
        System.out.println("\n========== Assigned Tutorings ==========");
        var tutorings = controller.getAssignedTutorings();
        if (tutorings.isEmpty()) {
            System.out.println("No tutorings assigned");
        } else {
            tutorings.forEach(t -> System.out.println(
                    "ID: " + t.getId() + " | Subject: " + t.getSubject() +
                    " | Status: " + t.getStatus()));
        }
    }

    private void markTutoringCompleted(TutorController controller) {
        System.out.println("\n========== Mark Tutoring as Completed ==========");
        System.out.print("Enter tutoring ID: ");
        int tutoringId = scanner.nextInt();
        scanner.nextLine();

        if (controller.markTutoringCompleted(tutoringId)) {
            System.out.println(" Tutoring marked as completed");
        } else {
            System.out.println(" Error marking tutoring");
        }
    }

    private void showStudentMenu(StudentController controller) {
        boolean active = true;
        while (active) {
            System.out.println("\n========== Student Menu ==========");
            System.out.println("1. Schedule Tutoring");
            System.out.println("2. View My Tutorings");
            System.out.println("3. Cancel Tutoring");
            System.out.println("4. Leave Feedback");
            System.out.println("5. Exit");
            System.out.print("Select an option: ");

            int option = getIntInput();
            scanner.nextLine();

            switch (option) {
                case 1:
                    scheduleTutoring(controller);
                    break;
                case 2:
                    viewMyTutorings(controller);
                    break;
                case 3:
                    cancelTutoring(controller);
                    break;
                case 4:
                    leaveFeedback(controller);
                    break;
                case 5:
                    active = false;
                    break;
                default:
                    System.out.println("Invalid option");
            }
        }
    }

    private void searchTutors() {
        System.out.println("\n========== Available Tutors ==========");
        var tutors = tutorService.listTutors();
        if (tutors == null || tutors.isEmpty()) {
            System.out.println("No tutors available");
        } else {
            tutors.forEach(t -> System.out.println(
                    "ID: " + t.getId() + " | Name: " + t.getName() +
                    " | Specialty: " + t.getSpecialty()));
        }
    }

    private void scheduleTutoring(StudentController controller) {
        System.out.println("\n========== Schedule Tutoring ==========");
        System.out.println("Search available tutoring sessions by subject name.");
        System.out.print("Enter subject name: ");
        String subjectName = scanner.nextLine().trim();

        if (subjectName.isEmpty()) {
            System.out.println(" Invalid subject name");
            return;
        }

        System.out.println("\nSearching for available tutoring sessions in " + subjectName + "...");
        
        if (controller.scheduleTutoringBySubject(subjectName)) {
            System.out.println(" Successfully scheduled for tutoring");
        } else {
            System.out.println(" No available tutoring sessions found for subject: " + subjectName);
        }
    }

    private void viewMyTutorings(StudentController controller) {
        System.out.println("\n========== My Tutorings ==========");
        var tutorings = controller.getMyTutorings();
        if (tutorings == null || tutorings.isEmpty()) {
            System.out.println("No tutorings scheduled");
        } else {
            for (int i = 0; i < tutorings.size(); i++) {
                var t = tutorings.get(i);
                System.out.println((i+1) + ". ID: " + t.getId() + 
                        " | Subject: " + t.getSubject() +
                        " | Tutor ID: " + t.getTutor_id() +
                        " | Status: " + t.getStatus() + 
                        " | Date: " + t.getFecha() + 
                        " | Time: " + t.getHora());
            }
        }
    }

    private void createTutoring(StudentController controller) {
        System.out.println("\n========== Create Tutoring ==========");
        
        System.out.println("\n--- Available Subjects ---");
        System.out.println("Enter materia ID for tutoring: ");
        System.out.println("(Common IDs: 1=Math, 2=Physics, 3=Chemistry, etc.)");
        System.out.print("Materia ID: ");
        int materiaId = scanner.nextInt();
        scanner.nextLine();
        
        if (materiaId <= 0) {
            System.out.println("Invalid materia ID");
            return;
        }

        System.out.println("\n--- Available Days ---");
        System.out.println("Monday, Tuesday, Wednesday, Thursday, Friday, Saturday, Sunday");
        System.out.print("Enter preferred day (e.g., Monday or Lunes): ");
        String preferredDay = scanner.nextLine().trim();
        
        System.out.print("Enter preferred time (HH:mm): ");
        String preferredTime = scanner.nextLine().trim();

        System.out.println("\nSearching for available tutors...");
        
        if (controller.scheduleWithAutoAssignment(materiaId, preferredDay, preferredTime)) {
            System.out.println("Tutoring created successfully!");
        } else {
            System.out.println("Could not find an available tutor for the requested time");
        }
    }

    private void reviewRegisteredTutorings(StudentController controller) {
        System.out.println("\n========== Registered Tutorings ==========");
        var tutorings = controller.getMyTutorings();
        if (tutorings.isEmpty()) {
            System.out.println("No tutorings registered");
        } else {
            for (int i = 0; i < tutorings.size(); i++) {
                var t = tutorings.get(i);
                System.out.println((i+1) + ". ID:" + t.getId() + " | Subject:" + t.getSubject() +
                    " | Status:" + t.getStatus() + " | Date:" + t.getFecha() + " Time:" + t.getHora());
            }
        }
    }

    private void cancelTutoring(StudentController controller) {
        System.out.println("\n========== Cancel Tutoring ==========");
        System.out.print("Enter tutoring ID to cancel: ");
        int tutoringId = scanner.nextInt();
        scanner.nextLine();

        if (controller.cancelTutoring(tutoringId)) {
            System.out.println(" Tutoring cancelled successfully");
        } else {
            System.out.println(" Error cancelling tutoring");
        }
    }

    private void leaveFeedback(StudentController controller) {
        System.out.println("\n========== Leave Feedback ==========");
        System.out.print("Enter tutoring ID (tutoria_id): ");
        int tutoriaId = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter rating (1-5): ");
        int rating = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Enter your comments: ");
        String comment = scanner.nextLine();

        if (controller.leaveFeedbackForTutoring(tutoriaId, rating, comment)) {
            System.out.println(" Feedback submitted successfully");
        } else {
            System.out.println(" Error submitting feedback");
        }
    }
}
