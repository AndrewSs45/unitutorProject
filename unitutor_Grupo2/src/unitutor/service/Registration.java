package unitutor.service;

import java.util.ArrayList;
import java.util.Scanner;

import unitutor.model.Student;
import unitutor.model.Tutor;
import unitutor.model.Subject;

public class Registration {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        ArrayList<Tutor> tutors = new ArrayList<>();
        ArrayList<Subject> subjects = new ArrayList<>();

        boolean exit = false;
        while (!exit) {
            System.out.println("\nSelect an option:");
            System.out.println("1. Register student");
            System.out.println("2. Register tutor");
            System.out.println("3. Register subject");
            System.out.println("4. Show all records");
            System.out.println("5. Exit");
            int option = sc.nextInt();
            sc.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Name: ");
                    String studentName = sc.nextLine();
                    System.out.print("Email: ");
                    String studentEmail = sc.nextLine();
                    students.add(new Student(studentName, studentEmail));
                    System.out.println("Student registered.");
                    break;
                case 2:
                    System.out.print("Name: ");
                    String tutorName = sc.nextLine();
                    System.out.print("Email: ");
                    String tutorEmail = sc.nextLine();
                    System.out.print("Phone: ");
                    String tutorPhone = sc.nextLine();
                    System.out.print("Subject: ");
                    String tutorSubject = sc.nextLine();
                    tutors.add(new Tutor(tutorName, tutorEmail, tutorPhone, tutorSubject));
                    System.out.println("Tutor registered.");
                    break;
                case 3:
                    System.out.print("Subject name: ");
                    String subjectName = sc.nextLine();
                    System.out.print("Description: ");
                    String subjectDesc = sc.nextLine();
                    subjects.add(new Subject(subjectName, subjectDesc));
                    System.out.println("Subject registered.");
                    break;
                case 4:
                    System.out.println("\n--- Students ---");
                    students.forEach(System.out::println);
                    System.out.println("\n--- Tutors ---");
                    tutors.forEach(System.out::println);
                    System.out.println("\n--- Subjects ---");
                    subjects.forEach(System.out::println);
                    break;
                case 5:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid option.");
            }
        }

        sc.close();
    }
}

