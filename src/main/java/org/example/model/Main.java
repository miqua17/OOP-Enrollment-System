package org.example;
import java.util.*;


import org.example.model.Course;
import org.example.model.Instructor;
import org.example.model.Student;
import org.example.service.CourseRegistration;
import org.example.service.InstructorRegistration;
import org.example.service.StudentRegistration;
import org.example.service.TuitionFeePayment;


public class Main {
    public static void main(String[] args) {

        StudentRegistration studentRegistration = new StudentRegistration();


        //SAVE STUDENT
        studentRegistration.saveStudent(new Student(1, "John Wick", "Infoman"));
        studentRegistration.saveStudent(new Student(2, "Joe Mendoze", "BSIT"));
        studentRegistration.saveStudent(new Student(3, "John Ray", "BSIT"));

        //READ
        studentRegistration.displayAllStudent();

        //UPDATE
        studentRegistration.updateStudent(new Student(1,"Warrior", "BSIT"));
        studentRegistration.updateStudent(new Student(1,"Warrior", "BSIT"));



        //DElETE
        studentRegistration.delete(new Student(1, "Warrior", "BSIT"));

        //**Instructor REGISTRATION**
        InstructorRegistration instructorRegistration = new InstructorRegistration();

        //SAVE INSTRUCTOR
        instructorRegistration.saveInstructor(new Instructor(3, "John", "BSIT"));
        instructorRegistration.saveInstructor(new Instructor(5, "John Wak", "Marketing"));


        //READ
        instructorRegistration.displayAllInstructor();

        //UPDATE
        instructorRegistration.updateInstructor(new Instructor(5,"Joe", "Comsci"));

        //DElETE
        instructorRegistration.delete(new Instructor(5, "Joe", "Comsci"));


        //**COURSE REGISTRATION**
        CourseRegistration courseRegistration = new CourseRegistration();

        //CREATE
        courseRegistration.saveCourse(new Course(1,"Intep", "BSIT"));

        //READ
        courseRegistration.displayAllCourse();

        //UPDATE
        courseRegistration.updateCourse(new Course(1, "Info", "BSIT"));

        //DELETE
        courseRegistration.deleteCourse(new Course(1, "Integ", "BSIT"));

        //Tuition
        TuitionFeePayment tuition = new TuitionFeePayment();
        tuition.calculateTuitionFee(1, 5);
        tuition.makePayment(1000);
        System.out.println(tuition);


        //Abstract Student
        Student student= new Student();
        student.mainTask();

        //Abstract Teacher
        Instructor teacher = new Instructor();
        teacher.mainTask();










    }
}