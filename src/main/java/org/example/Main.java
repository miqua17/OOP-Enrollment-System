package org.example;

import org.example.model.*;
import org.example.service.*;
import java.util.Scanner;

public class Main {
    private static Scanner scanner = new Scanner(System.in);

    // Initialize Services
    private static final IStudentService studentService = new StudentServiceImpl();
    private static IInstructorService instructorService = new InstructorServiceImpl();
    private static final IEnrollmentService enrollmentService = new EnrollmentServiceImpl();
    private static final ITuitionService tuitionService = new TuitionServiceImpl();

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=== SCHOOL MANAGEMENT SYSTEM ===");

        while (running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Student Management");
            System.out.println("2. Enrollment & Department View");
            System.out.println("3. Tuition & Payments");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            switch (choice) {
                case 1:
                    studentMenu();
                    break;
                case 2:
                    enrollmentMenu();
                    break;
                case 3:
                    tuitionMenu();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting system...");
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    private static void studentMenu() {
        System.out.println("\n--- STUDENT MANAGEMENT ---");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.print("Option: ");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
            System.out.print("Enter ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Program: ");
            String program = scanner.nextLine();

            studentService.addStudent(new Student(id, name, program));
            System.out.println("Student added successfully!");
        } else {
            for (Student s : studentService.getAllStudents()) {
                s.display();
            }
        }
    }

    private static void enrollmentMenu() {
        // Pre-setup a Section for demo purposes
        Section itSection = new Section(101, "BSIT-1A", 2);

        System.out.println("\n--- ENROLLMENT ---");
        System.out.println("Attempting to enroll a student in " + itSection.getSectionName() + " (Capacity: 2)");

        System.out.print("Enter Student Name: ");
        String name = scanner.nextLine();
        Student tempStudent = new Student(999, name, "BSIT");

        // STAGE 6: SILENT OPERATOR - Handling the Checked Exception
        try {
            enrollmentService.enrollStudentInSection(tempStudent, itSection);
        } catch (SectionFullException e) {
            System.err.println("CRITICAL ERROR: " + e.getMessage());
        }
    }

    private static void tuitionMenu() {
        System.out.println("\n--- TUITION ---");
        System.out.print("Enter units to calculate: ");
        int units = scanner.nextInt();

        double total = tuitionService.calculateFee(units, 0.10); // 10% discount default
        System.out.println("Total Tuition (10% Discount applied): " + total);

        System.out.print("Enter payment amount: ");
        double payment = scanner.nextDouble();
        tuitionService.makePayment(payment);

        System.out.println("Remaining Balance: " + tuitionService.getRemainingBalance());
    }

    public static IInstructorService getInstructorService() {
        return instructorService;
    }

    public static void setInstructorService(IInstructorService instructorService) {
        Main.instructorService = instructorService;
    }
}