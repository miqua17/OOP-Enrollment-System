package org.example.service;

import org.example.model.Instructor;
import org.example.model.Section;
import java.util.ArrayList;

public class InstructorServiceImpl implements IInstructorService {

    private ArrayList<Instructor> instructorList = new ArrayList<>();

    @Override
    public void addInstructor(Instructor instructor) {
        for (Instructor inst : instructorList) {
            if (inst.getID() == instructor.getID()) {
                System.out.println("Error: Instructor ID " + instructor.getID() + " already exists.");
                return;
            }
        }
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

    @Override
    public void updateInstructor(Instructor instructor) {
        for (int i = 0; i < instructorList.size(); i++) {
            if (instructorList.get(i).getID() == instructor.getID()) {
                instructorList.set(i, instructor);
                System.out.println("Instructor updated successfully.");
                return;
            }
        }
        System.out.println("Instructor ID " + instructor.getID() + " not found.");
    }

    @Override
    public void removeInstructor(int instructorID) {
        boolean removed = instructorList.removeIf(inst -> inst.getID() == instructorID);
        if (removed) {
            System.out.println("Instructor deleted successfully.");
        } else {
            System.out.println("Instructor ID " + instructorID + " not found.");
        }
    }

    @Override
    public ArrayList<Instructor> getAllInstructors() {
        return instructorList;
    }
}