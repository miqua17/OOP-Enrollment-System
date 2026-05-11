package org.example.model;

import java.util.ArrayList;

public class Section {

    private int sectionID;
    private String sectionName;
    private int maxCapacity;
    private Instructor assignedInstructor;
    private ArrayList<Student> enrolledStudents;

    public Section() {
        this.enrolledStudents = new ArrayList<>();
    }

    public Section(int sectionID, String sectionName, int maxCapacity) {
        this.sectionID = sectionID;
        this.sectionName = sectionName;
        this.maxCapacity = maxCapacity;
        this.enrolledStudents = new ArrayList<>();
    }

    public Section(String s, int i) {
    }

    public int getSectionID() {
        return sectionID;
    }

    public void setSectionID(int sectionID) {
        this.sectionID = sectionID;
    }

    public String getSectionName() {
        return sectionName;
    }

    public void setSectionName(String sectionName) {
        this.sectionName = sectionName;
    }

    public int getMaxCapacity() {

        return maxCapacity;
    }

    public void setMaxCapacity(int maxCapacity) {

        this.maxCapacity = maxCapacity;
    }

    public Instructor getAssignedInstructor() {

        return assignedInstructor;
    }

    public void setAssignedInstructor(Instructor assignedInstructor) {

        this.assignedInstructor = assignedInstructor;
    }

    public ArrayList<Student> getEnrolledStudents() {

        return enrolledStudents;
    }

    @Override
    public String toString() {
        return "Section{" +
                "sectionID=" + sectionID +
                ", sectionName='" + sectionName + '\'' +
                ", enrolled=" + enrolledStudents.size() + "/" + maxCapacity +
                '}';
    }
}
