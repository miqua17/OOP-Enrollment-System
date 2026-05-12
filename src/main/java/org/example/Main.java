package org.example;

import org.example.model.*;
import org.example.service.*;
import java.util.Scanner;
import java.util.InputMismatchException;
import java.util.ArrayList;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static final IStudentService studentService = new StudentServiceImpl();
    private static final IEnrollmentService enrollmentService = new EnrollmentServiceImpl();
    private static final ITuitionService tuitionService = new TuitionServiceImpl();

    private static ArrayList<Section> sectionList = new ArrayList<>();

    public static void main(String[] args) {
        sectionList.add(new Section(101, "BSIT-1A", 2));

        boolean running = true;
        System.out.println("=== SCHOOL MANAGEMENT SYSTEM ===");

        while (running) {
            System.out.println("\nMAIN MENU");
            System.out.println("1. Student Management");
            System.out.println("2. Section Management (Add Section)");
            System.out.println("3. Enrollment (Assign Student to Section)");
            System.out.println("4. Tuition & Payments");
            System.out.println("5. Exit");

            int choice = getValidInt("Select an option: ");

            switch (choice) {
                case 1: studentMenu(); break;
                case 2: sectionMenu(); break;
                case 3: enrollmentMenu(); break;
                case 4: tuitionMenu(); break;
                case 5: running = false; break;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private static int getValidInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = scanner.nextInt();
                scanner.nextLine();
                return value;
            } catch (InputMismatchException e) {
                System.out.println("ERROR: Please enter a number only.");
                scanner.nextLine();
            }
        }
    }

    private static void studentMenu() {
        System.out.println("\n--- STUDENT MANAGEMENT ---");
        System.out.println("1. Register New Student");
        System.out.println("2. View All Registered Students");
        int choice = getValidInt("Option: ");

        if (choice == 1) {
            int id = getValidInt("Enter ID: ");
            System.out.print("Enter Name: ");
            String name = scanner.nextLine();
            System.out.print("Enter Program: ");
            String program = scanner.nextLine();

            studentService.addStudent(new Student(id, name, program));
        } else {
            ArrayList<Student> list = studentService.getAllStudents();
            if (list.isEmpty()) {
                System.out.println("Registry is empty.");
            } else {
                for (Student s : list) { s.display(); }
            }
        }
    }

    private static void sectionMenu() {
        System.out.println("\n--- SECTION MANAGEMENT ---");
        int id = getValidInt("Enter New Section ID: ");

        for (Section s : sectionList) {
            if (s.getSectionID() == id) {
                System.out.println("CRITICAL ERROR: Section ID " + id + " already exists.");
                return;
            }
        }

        System.out.print("Enter Section Name (e.g., BSIT-1B): ");
        String name = scanner.nextLine();

        for (Section s : sectionList) {
            if (s.getSectionName().equalsIgnoreCase(name)) {
                System.out.println("CRITICAL ERROR: Section Name " + name + " already exists.");
                return;
            }
        }

        int capacity = getValidInt("Enter Max Student Capacity: ");

        sectionList.add(new Section(id, name, capacity));
        System.out.println("SUCCESS: Section " + name + " added to the system.");
    }

    private static void enrollmentMenu() {
        System.out.println("\n--- ENROLLMENT ---");
        if (sectionList.isEmpty()) {
            System.out.println("ERROR: No sections available. Create one in menu 2 first.");
            return;
        }

        System.out.println("Available Sections:");
        for (int i = 0; i < sectionList.size(); i++) {
            Section s = sectionList.get(i);
            System.out.println(i + ". " + s.getSectionName() + " (Full: " + s.getEnrolledStudents().size() + "/" + s.getMaxCapacity() + ")");
        }

        int sectionChoice = getValidInt("Select Section Number: ");
        if (sectionChoice < 0 || sectionChoice >= sectionList.size()) {
            System.out.println("Invalid selection.");
            return;
        }

        Section selectedSection = sectionList.get(sectionChoice);
        int studentId = getValidInt("Enter Student ID to enroll: ");

        // Find student in registry
        Student target = null;
        for (Student s : studentService.getAllStudents()) {
            if (s.getID() == studentId) target = s;
        }

        if (target != null) {
            try {
                enrollmentService.enrollStudentInSection(target, selectedSection);
            } catch (SectionFullException e) {
                System.out.println("CRITICAL ERROR: " + e.getMessage());
            }
        } else {
            System.out.println("ERROR: Student ID not found. Register them in menu 1 first.");
        }
    }

    private static void tuitionMenu() {
        System.out.println("\n--- TUITION ---");
        int units = getValidInt("Enter units: ");
        double total = tuitionService.calculateFee(units, 0.0);
        System.out.println("Calculated Tuition: " + total);

        System.out.print("Enter payment: ");
        if(scanner.hasNextDouble()) {
            double payment = scanner.nextDouble();
            tuitionService.makePayment(payment);
            System.out.println("Remaining Balance: " + tuitionService.getRemainingBalance());
        }
        scanner.nextLine();
    }
}