package org.example.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.example.model.*;
import org.example.service.*;

public class EnrollmentServiceTest {

    private IEnrollmentService enrollmentService;
    private ITuitionService tuitionService;
    private IInstructorService instructorService;

    @BeforeEach
    public void setUp() {
        enrollmentService = new EnrollmentServiceImpl();
        tuitionService = new TuitionServiceImpl();
        instructorService = new InstructorServiceImpl();
    }

    // TEST 1: Critical Validation - Section Capacity (From your snippet)
    @Test
    public void testSectionCapacityLimit() throws SectionFullException {
        Section smallSection = new Section(1, "Test-Sec", 1); // Max capacity = 1
        Student s1 = new Student(101, "First Student", "IT");
        Student s2 = new Student(102, "Second Student", "IT");

        enrollmentService.enrollStudentInSection(s1, smallSection);
        assertEquals(1, smallSection.getEnrolledStudents().size());

        // Attempt to enroll second student into a section of 1
        enrollmentService.enrollStudentInSection(s2, smallSection);

        // Assert that the size stayed at 1 and did not increase to 2
        assertEquals(1, smallSection.getEnrolledStudents().size(), "Should reject student when full");
    }

    // TEST 2: Tuition Calculation - Standard Rate
    @Test
    public void testTuitionCalculation() {
        // Based on your TuitionServiceImpl: 1000.00 per unit
        // 12 units * 1000 = 12000. No discount (0.0)
        double expected = 12000.00;
        double actual = tuitionService.calculateFee(12, 0.0);

        assertEquals(expected, actual, "Tuition calculation for 12 units should be 12000");
    }

    // TEST 3: Tuition Calculation - Discount Logic
    @Test
    public void testTuitionDiscount() {
        // 10 units * 1000 = 10000. 20% discount (0.20) = 8000
        double expected = 8000.00;
        double actual = tuitionService.calculateFee(10, 0.20);

        assertEquals(expected, actual, "Tuition with 20% discount should be 8000");
    }

    // TEST 4: Payment Logic - Balance Update and Overpayment
    @Test
    public void testPaymentAndOverpayment() {
        tuitionService.calculateFee(5, 0.0); // 5000.00 balance
        tuitionService.makePayment(2000.00);
        assertEquals(3000.00, tuitionService.getRemainingBalance(), "Balance should be 3000 after partial payment");

        // Test overpayment protection (Balance should not go negative)
        tuitionService.makePayment(4000.00);
        assertEquals(0.0, tuitionService.getRemainingBalance(), "Balance should cap at 0 and not be negative");
    }

    // TEST 5: Instructor Management - Assignment Logic
    @Test
    public void testInstructorAssignment() {
        Instructor instructor = new Instructor(50, "Prof. Reyes", "Computer Science");
        Section section = new Section(10, "BSIT-2A", 35);

        instructorService.assignInstructorToSection(instructor, section);

        assertNotNull(section.getAssignedInstructor(), "Section should have an assigned instructor");
        assertEquals("Prof. Reyes", section.getAssignedInstructor().getName(), "Assigned instructor name should match");
    }
}