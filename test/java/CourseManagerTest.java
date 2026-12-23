package java;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import main.java.Course;
import main.java.CourseManager;

public class CourseManagerTest {
    private CourseManager manager;

    @BeforeEach
    void setUp() {
        manager = new CourseManager();
    }

    // TC-01: Add a valid student (Success)
    @Test
    void testAddStudentSuccess() {
        String result = manager.addStudent("S101", "Batool", "batool@example.com");

        assertTrue(result.startsWith("Success:"));
        assertTrue(manager.studentExists("S101"));
    }

    // TC-02: Reject duplicate student ID even with whitespace/case differences (Failure)
    @Test
    void testAddDuplicateStudentFails() {
        manager.addStudent("S101", "Batool", "batool@example.com");

        String duplicateResult = manager.addStudent(" s101 ", "Batool Two", "b2@example.com");

        assertTrue(duplicateResult.startsWith("Error:"));
    }

    // TC-03: Add courses and filter only available ones
    @Test
    void testGetAvailableCoursesFiltersUnavailable() {
        manager.addCourse("CS101", "Intro to Java", 3, true);
        manager.addCourse("CS102", "Advanced Systems", 4, false);

        List<Course> available = manager.getAvailableCourses();

        assertEquals(1, available.size());
        assertEquals("CS101", available.get(0).getCourseCode());
    }

    // TC-04: Register student in an available course and view it (Success)
    @Test
    void testRegisterStudentInCourseSuccess() {
        manager.addStudent("S101", "Batool", "batool@example.com");
        manager.addCourse("CS101", "Intro to Java", 3, true);

        String result = manager.registerStudentInCourse("S101", "CS101");
        List<Course> registered = manager.getRegisteredCourses("S101");

        assertTrue(result.startsWith("Success:"));
        assertEquals(1, registered.size());
        assertEquals("CS101", registered.get(0).getCourseCode());
    }

    // TC-05: Reject registration in an unavailable course (Failure)
    @Test
    void testRegisterInUnavailableCourseFails() {
        manager.addStudent("S101", "Batool", "batool@example.com");
        manager.addCourse("CS102", "Advanced Systems", 4, false);

        String result = manager.registerStudentInCourse("S101", "CS102");

        assertTrue(result.startsWith("Error:"));
        assertTrue(manager.getRegisteredCourses("S101").isEmpty());
    }

    // TC-06: Reject duplicate registration and unknown student (Failure)
    @Test
    void testDuplicateRegistrationAndMissingStudentFail() {
        manager.addStudent("S101", "Batool", "batool@example.com");
        manager.addCourse("CS101", "Intro to Java", 3, true);
        manager.registerStudentInCourse("S101", "CS101");

        String duplicateResult = manager.registerStudentInCourse("S101", "cs101");
        String missingStudentResult = manager.registerStudentInCourse("S999", "CS101");

        assertTrue(duplicateResult.startsWith("Error:"));
        assertTrue(missingStudentResult.startsWith("Error:"));
        assertFalse(manager.studentExists("S999"));
    }
}