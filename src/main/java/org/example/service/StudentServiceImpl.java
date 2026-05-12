package org.example.service;

import org.example.model.Student;
import java.util.ArrayList;

public class StudentServiceImpl implements IStudentService {

    private ArrayList<Student> studentList = new ArrayList<>();

    @Override
    public void addStudent(Student student) {
        for (Student s : studentList) {
            if (s.getID() == student.getID()) {
                System.out.println("CRITICAL ERROR: Student ID " + student.getID() + " already exists.");
                return; // EXIT immediately
            }
        }
        studentList.add(student);
        System.out.println("SUCCESS: Student added successfully!");
    }

    @Override
    public void updateStudent(Student student) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getID() == student.getID()) {
                studentList.set(i, student);
                return;
            }
        }
        System.out.println("Student ID " + student.getID() + " not found.");
    }

    @Override
    public void removeStudent(int studentID) {
        for (int i = 0; i < studentList.size(); i++) {
            if (studentList.get(i).getID() == studentID) {
                studentList.remove(i);
                System.out.println("Student deleted successfully.");
                return;
            }
        }
        System.out.println("Student ID " + studentID + " not found.");
    }

    @Override
    public ArrayList<Student> getAllStudents() {
        return studentList;
    }
}
