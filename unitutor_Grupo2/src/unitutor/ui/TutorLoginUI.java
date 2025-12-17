package unitutor.ui;

import unitutor.model.Tutor;
import unitutor.service.TutorAuthService;
import unitutor.repository.TutorRepository;
import java.util.Scanner;


public class TutorLoginUI {
    private TutorAuthService authService;
    private Scanner scanner;

    public TutorLoginUI() {
        this.authService = new TutorAuthService(new TutorRepository());
        this.scanner = new Scanner(System.in);
    }

    public Tutor showLoginForm() {
        System.out.println("\n========== Tutor Login ==========");
        System.out.print("Enter your ID: ");
        int tutorId = scanner.nextInt();
        scanner.nextLine();

        Tutor tutor = authService.loginByID(tutorId);
        authService.displayWelcomeMessage(tutor);
        
        return tutor;
    }
}

