package org.example.service;

import org.example.model.Department;
import org.example.model.Section;
import org.example.model.Student;

public class EnrollmentServiceImpl implements IEnrollmentService {

    @Override
    public void enrollStudentInSection(Student student, Section section) throws SectionFullException {

        for (Student s : section.getEnrolledStudents()) {
            if (s.getID() == student.getID()) {
                System.out.println("ERROR: Student is already enrolled in this section.");
                return;
            }
        }


        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {
            throw new SectionFullException("Section " + section.getSectionName() + " is full.");
        }

        section.getEnrolledStudents().add(student);
        System.out.println("SUCCESS: Enrolled " + student.getName() + " in " + section.getSectionName());
    }
    @Override
    public void viewDepartmentHierarchy(Department department) {
        // Implement hierarchy viewing logic here as per Phase 2
    }
}