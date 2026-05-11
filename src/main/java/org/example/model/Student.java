package org.example.model;

public class Student extends Person {

    private String program;

    public Student() {

    }

    public Student(int ID, String name, String program) {
        super(ID, name);
        this.program = program;
    }

    public Student(String number, String micoelo) {
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public void display() {
        System.out.printf("Student ID: %s \n", getID());
        System.out.printf("Student Name: %s \n", getName());
        System.out.printf("Student Program: %s \n\n", getProgram());
    }

    @Override
    public void mainTask() {
        System.out.println("I study");
    }

    @Override
    public String toString() {
        return "Student{" +
                "studentID='" + getID() + '\'' +
                ", studentName='" + getName() + '\'' +
                ", program='" + program + '\'' +
                '}';
    }
}
