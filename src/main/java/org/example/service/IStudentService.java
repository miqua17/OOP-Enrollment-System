package org.example.service;

import org.example.model.Student;
import java.util.ArrayList;

public interface IStudentService {

    void addStudent(Student student);

    void updateStudent(Student student);

    void removeStudent(int studentID);

    ArrayList<Student> getAllStudents();
}
