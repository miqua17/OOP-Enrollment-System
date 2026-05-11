package org.example.service;

import org.example.model.Department;
import org.example.model.Instructor;
import org.example.model.Section;
import org.example.model.Student;

public class EnrollmentServiceImpl implements IEnrollmentService {

    @Override
    public void enrollStudentInSection(Student student, Section section) throws SectionFullException {
        if (section.getEnrolledStudents().size() >= section.getMaxCapacity()) {

            throw new SectionFullException("Cannot enroll " + student.getName() +
                    ". Section " + section.getSectionName() +
                    " has reached its limit of " + section.getMaxCapacity() + ".");
        }


        section.getEnrolledStudents().add(student);
        System.out.println("Student " + student.getName() + " enrolled in " +
                section.getSectionName() + " successfully.");
    }

    @Override
    public void viewDepartmentHierarchy(Department department) {
    }
}