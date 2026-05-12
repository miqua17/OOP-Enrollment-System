package org.example.service;

import org.example.model.Instructor;
import org.example.model.Section;
import java.util.ArrayList;

public interface IInstructorService {
    void addInstructor(Instructor instructor);
    void assignInstructorToSection(Instructor instructor, Section section);
    Instructor getInstructorDetails(int instructorID);

    // Added to restore functionality while following Phase 1 rules
    void updateInstructor(Instructor instructor);
    void removeInstructor(int instructorID);
    ArrayList<Instructor> getAllInstructors();
}