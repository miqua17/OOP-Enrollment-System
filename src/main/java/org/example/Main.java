package org.example;

import org.example.model.*;
import org.example.service.*;
// Import your custom exception
// import org.example.exception.SectionFullException;

public class Main {
    public static void main(String[] args) {

        // STUDENT
        IStudentService studentService = new StudentServiceImpl();

        // ADD
        studentService.addStudent(new Student(1, "John Wick", "Infoman"));
        studentService.addStudent(new Student(2, "Joe Mendoza", "BSIT"));
        studentService.addStudent(new Student(3, "John Ray", "BSIT"));

        // READ
        System.out.println("=== ALL STUDENTS ===");
        for (Student s : studentService.getAllStudents()) {
            s.display();
        }

        // UPDATE
        studentService.updateStudent(new Student(1, "Warrior", "BSIT"));

        // REMOVE
        studentService.removeStudent(1);

        // ── INSTRUCTOR ───────────────────────────────────
        InstructorServiceImpl instructorService = new InstructorServiceImpl();

        // ADD
        instructorService.addInstructor(new Instructor(3, "John", "BSIT"));
        instructorService.addInstructor(new Instructor(5, "John Wak", "Marketing"));

        // READ
        System.out.println("=== ALL INSTRUCTORS ===");
        for (Instructor inst : instructorService.getAllInstructors()) {
            inst.display();
        }

        // GET DETAILS
        Instructor found = instructorService.getInstructorDetails(5);
        if (found != null) {
            System.out.println("Details: " + found);
        }

        // UPDATE
        instructorService.updateInstructor(new Instructor(5, "Joe", "Comsci"));

        // REMOVE
        instructorService.removeInstructor(5);

        // COURSE
        ICourseService courseService = new CourseServiceImpl();

        // ADD
        courseService.addCourse(new Course(1, "Integrative Programming", "BSIT"));

        // READ
        System.out.println("=== ALL COURSES ===");
        for (Course c : courseService.getAllCourses()) {
            c.display();
        }

        // UPDATE
        courseService.updateCourse(new Course(1, "Information Management", "BSIT"));

        // REMOVE
        courseService.removeCourse(1);

        // TUITION
        ITuitionService tuitionService = new TuitionServiceImpl();

        double total = tuitionService.calculateFee(6, 0.10);
        System.out.println("Total Tuition Fee : " + total);

        tuitionService.makePayment(3000);
        System.out.println("Remaining Balance : " + tuitionService.getRemainingBalance());

        // SECTION & DEPARTMENT (ENROLLMENT)
        Section sec1 = new Section(1, "BSIT-1A", 30);
        Section sec2 = new Section(2, "BSIT-1B", 2);   // capacity is 2

        // Assign instructor to section
        Instructor prof = new Instructor(10, "Prof. Santos", "Data Structures");
        instructorService.assignInstructorToSection(prof, sec1);

        // Build department
        Department ccs = new Department(1, "College of Computer Studies");
        ccs.getSections().add(sec1);
        ccs.getSections().add(sec2);

        // Enroll students
        IEnrollmentService enrollmentService = new EnrollmentServiceImpl();

        Student s1 = new Student(2, "Joe Mendoza", "BSIT");
        Student s2 = new Student(3, "John Ray",    "BSIT");
        Student s3 = new Student(4, "Maria Cruz",  "BSIT");

        // ENROLLMENT WITH EXCEPTION HANDLING
        try {
            System.out.println("Starting Enrollment Process");

            // Should succeed (1/2)
            enrollmentService.enrollStudentInSection(s1, sec2);
            System.out.println("Success: " + s1.getName() + " enrolled in " + sec2.getSectionName());

            // Should succeed (2/2)
            enrollmentService.enrollStudentInSection(s2, sec2);
            System.out.println("Success: " + s2.getName() + " enrolled in " + sec2.getSectionName());

            // This should trigger the SectionFullException
            enrollmentService.enrollStudentInSection(s3, sec2);
            System.out.println("Success: " + s3.getName() + " enrolled.");

        } catch (SectionFullException e) {
            System.out.println("ENROLLMENT ERROR: " + e.getMessage());
        }


        try {
            enrollmentService.enrollStudentInSection(s1, sec1);
            enrollmentService.enrollStudentInSection(s2, sec1);
            System.out.println("Success: Students enrolled in " + sec1.getSectionName());
        } catch (SectionFullException e) {
            System.out.println(" ERROR: " + e.getMessage());
        }

        // View hierarchy
        enrollmentService.viewDepartmentHierarchy(ccs);

        // ABSTRACT mainTask()
        Student abstractStudent = new Student();
        abstractStudent.mainTask();

        Instructor abstractTeacher = new Instructor();
        abstractTeacher.mainTask();
    }
}