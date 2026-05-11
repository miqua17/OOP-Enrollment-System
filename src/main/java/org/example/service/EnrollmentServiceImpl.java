package org.example.service;

import org.example.model.Department;
import org.example.model.Instructor;
import org.example.model.Section;
import org.example.model.Student;

public class EnrollmentServiceImpl implements IEnrollmentService {

    @Override
    public void enrollStudentInSection(Student student, Section section) {
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            System.out.println("Enrollment failed: Section '" +
                    section.getSectionName() + "' is currently full.");
            return;
        }
        section.getEnrolledStudents().add(student);
        System.out.println("Student " + student.getName() +
                " enrolled in " + section.getSectionName() + " successfully.");
    }

    @Override
    public void viewDepartmentHierarchy(Department department) {
        System.out.println("============================================");
        System.out.println("  DEPARTMENT: " + department.getDepartmentName());
        System.out.println("============================================");

        if (department.getSections().isEmpty()) {
            System.out.println("  No sections found.");
            return;
        }

        for (Section section : department.getSections()) {
            System.out.println("\n  [SECTION] " + section.getSectionName() +
                    "  (" + section.getEnrolledStudents().size() +
                    "/" + section.getMaxCapacity() + " students)");

            Instructor instructor = section.getAssignedInstructor();
            if (instructor != null) {
                System.out.println("  Instructor : " + instructor.getName() +
                        " | Course(s): " + instructor.getCourses());
            } else {
                System.out.println("  Instructor : (none assigned)");
            }

            System.out.println("  Students   :");
            if (section.getEnrolledStudents().isEmpty()) {
                System.out.println("    (no students enrolled)");
            } else {
                for (Student s : section.getEnrolledStudents()) {
                    System.out.printf("    - [%d] %s | %s%n",
                            s.getID(), s.getName(), s.getProgram());
                }
            }
        }
        System.out.println("============================================");
    }
}
