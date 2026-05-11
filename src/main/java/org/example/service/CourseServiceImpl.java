package org.example.service;

import org.example.model.Course;
import java.util.ArrayList;

public class CourseServiceImpl implements ICourseService {

    private ArrayList<Course> courseList = new ArrayList<>();

    @Override
    public void addCourse(Course course) {
        courseList.add(course);
    }

    @Override
    public void updateCourse(Course course) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseID() == course.getCourseID()) {
                courseList.set(i, course);
                return;
            }
        }
        System.out.println("Course ID " + course.getCourseID() + " not found.");
    }

    @Override
    public void removeCourse(int courseID) {
        for (int i = 0; i < courseList.size(); i++) {
            if (courseList.get(i).getCourseID() == courseID) {
                courseList.remove(i);
                System.out.println("Course deleted successfully.");
                return;
            }
        }
        System.out.println("Course ID " + courseID + " not found.");
    }

    @Override
    public ArrayList<Course> getAllCourses() {
        return courseList;
    }
}
