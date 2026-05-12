package org.example.service;

import org.example.model.Course;
import java.util.ArrayList;

public interface ICourseService {

    void addCourse(Course course);

    void updateCourse(Course course);

    void removeCourse(int courseID);

    ArrayList<Course> getAllCourses();
}
