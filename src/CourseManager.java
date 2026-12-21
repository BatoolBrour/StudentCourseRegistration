import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CourseManager {
    private final Map<String, Student> studentsById = new HashMap<>();
    private final Map<String, Course> coursesByCode = new HashMap<>();
    private final Map<String, Set<String>> registrationsByStudent = new HashMap<>();

    public String addStudent(String studentId, String fullName, String email) {
        String key = normalizeKey(studentId);
        if (key.isEmpty()) {
            return "Error: Student ID cannot be empty.";
        }
        if (studentsById.containsKey(key)) {
            return "Error: A student with ID '" + studentId.trim() + "' already exists.";
        }

        try {
            Student student = new Student(studentId, fullName, email);
            studentsById.put(key, student);
            registrationsByStudent.putIfAbsent(key, new HashSet<>());
            return "Success: Student '" + student.getFullName() + "' added.";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    public String addCourse(String courseCode, String courseName, int creditHours, boolean available) {
        String key = normalizeKey(courseCode);
        if (key.isEmpty()) {
            return "Error: Course code cannot be empty.";
        }
        if (coursesByCode.containsKey(key)) {
            return "Error: A course with code '" + courseCode.trim() + "' already exists.";
        }

        try {
            Course course = new Course(courseCode, courseName, creditHours, available);
            coursesByCode.put(key, course);
            return "Success: Course '" + course.getCourseName() + "' added.";
        } catch (IllegalArgumentException e) {
            return "Error: " + e.getMessage();
        }
    }

    public List<Course> getAvailableCourses() {
        List<Course> availableCourses = new ArrayList<>();
        for (Course course : coursesByCode.values()) {
            if (course.isAvailable()) {
                availableCourses.add(course);
            }
        }
        return availableCourses;
    }

    public String registerStudentInCourse(String studentId, String courseCode) {
        String studentKey = normalizeKey(studentId);
        String courseKey = normalizeKey(courseCode);

        Student student = studentsById.get(studentKey);
        if (student == null) {
            return "Error: Student not found.";
        }

        Course course = coursesByCode.get(courseKey);
        if (course == null) {
            return "Error: Course not found.";
        }

        if (!course.isAvailable()) {
            return "Error: Course '" + course.getCourseCode() + "' is not available for registration.";
        }

        Set<String> studentCourses = registrationsByStudent.computeIfAbsent(studentKey, k -> new HashSet<>());
        if (studentCourses.contains(courseKey)) {
            return "Error: Student is already registered in '" + course.getCourseCode() + "'.";
        }

        studentCourses.add(courseKey);
        return "Success: Registered student '" + student.getStudentId() + "' in '" + course.getCourseCode() + "'.";
    }

    public List<Course> getRegisteredCourses(String studentId) {
        String studentKey = normalizeKey(studentId);
        List<Course> registeredCourses = new ArrayList<>();

        if (!studentsById.containsKey(studentKey)) {
            return registeredCourses;
        }

        Set<String> courseKeys = registrationsByStudent.get(studentKey);
        if (courseKeys == null || courseKeys.isEmpty()) {
            return registeredCourses;
        }

        for (String courseKey : courseKeys) {
            Course course = coursesByCode.get(courseKey);
            if (course != null) {
                registeredCourses.add(course);
            }
        }
        return registeredCourses;
    }

    public boolean studentExists(String studentId) {
        return studentsById.containsKey(normalizeKey(studentId));
    }

    private String normalizeKey(String value) {
        return value == null ? "" : value.trim().toLowerCase();
    }
}