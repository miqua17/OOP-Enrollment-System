package org.example.model;

public class Course {

    private int courseID;
    private String courseName;
    private String program;

<<<<<<< HEAD
    public Course() {}

    public Course(int courseID, String courseName, String program) {
=======
    public Course(){

    }

    public Course(int courseID, String courseName, String program){
>>>>>>> aeda6430de260965950a436c072238a10c545d7e
        this.courseID = courseID;
        this.courseName = courseName;
        this.program = program;
    }

<<<<<<< HEAD
    public int getCourseID() {
        return courseID;
    }

    public void setCourseID(int courseID) {
        this.courseID = courseID;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public String getProgram() {
        return program;
    }

    public void setProgram(String program) {
        this.program = program;
    }

    public void display() {
=======
    public int getCourseID(){
        return courseID;
    }

    public void setCourseID(int courseID){
        this.courseID = courseID;
    }

    public String getCourseName(){
        return courseName;
    }

    public void setCourseName(String courseName){
        this.courseName = courseName;
    }

    public String getProgram(){
        return program;
    }

    public void setProgram(String program){
        this.program = program;
    }

    public void display(){
>>>>>>> aeda6430de260965950a436c072238a10c545d7e
        System.out.printf("Course ID: %s \n", getCourseID());
        System.out.printf("Course Name: %s \n", getCourseName());
        System.out.printf("Program: %s \n", getProgram());
    }

    @Override
    public String toString() {
        return "Course{" +
                "courseID='" + courseID + '\'' +
                ", courseName='" + courseName + '\'' +
                ", program='" + program + '\'' +
                '}';
    }
<<<<<<< HEAD
}
=======
}
>>>>>>> aeda6430de260965950a436c072238a10c545d7e
