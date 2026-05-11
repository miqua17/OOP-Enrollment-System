package org.example.service;

import org.example.model.Instructor;
import org.example.model.Section;
import java.util.ArrayList;

public class InstructorServiceImpl implements IInstructorService {

    private ArrayList<Instructor> instructorList = new ArrayList<>();

    @Override
    public void addInstructor(Instructor instructor) {
        instructorList.add(instructor);
    }

    @Override
    public void assignInstructorToSection(Instructor instructor, Section section) {
        section.setAssignedInstructor(instructor);
        System.out.println("Instructor " + instructor.getName() +
                " assigned to section " + section.getSectionName() + ".");
    }

    @Override
    public Instructor getInstructorDetails(int instructorID) {
        for (Instructor inst : instructorList) {
            if (inst.getID() == instructorID) {
                return inst;
            }
        }
        return null;
    }

    // Additional helpers kept from original InstructorRegistration logic
    public void updateInstructor(Instructor instructor) {
        for (int i = 0; i < instructorList.size(); i++) {
            if (instructorList.get(i).getID() == instructor.getID()) {
                instructorList.set(i, instructor);
                return;
            }
        }
        System.out.println("Instructor ID " + instructor.getID() + " not found.");
    }

    public void removeInstructor(int instructorID) {
        for (int i = 0; i < instructorList.size(); i++) {
            if (instructorList.get(i).getID() == instructorID) {
                instructorList.remove(i);
                System.out.println("Instructor deleted successfully.");
                return;
            }
        }
        System.out.println("Instructor ID " + instructorID + " not found.");
    }

    public ArrayList<Instructor> getAllInstructors() {
        return instructorList;
    }
}
