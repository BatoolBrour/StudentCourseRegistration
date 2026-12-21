import java.util.Objects;

public class Course {
    private final String courseCode;
    private String courseName;
    private int creditHours;
    private boolean available;

    public Course(String courseCode, String courseName, int creditHours, boolean available) {
        this.courseCode = requireNonBlank(courseCode, "Course code");
        setCourseName(courseName);
        setCreditHours(creditHours);
        this.available = available;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = requireNonBlank(courseName, "Course name");
    }

    public int getCreditHours() {
        return creditHours;
    }

    public void setCreditHours(int creditHours) {
        if (creditHours <= 0) {
            throw new IllegalArgumentException("Credit hours must be a positive number.");
        }
        this.creditHours = creditHours;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    private String requireNonBlank(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Course)) return false;
        Course other = (Course) o;
        return courseCode.equalsIgnoreCase(other.courseCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(courseCode.toLowerCase());
    }

    @Override
    public String toString() {
        String status = available ? "Available" : "Unavailable";
        return "Course{code='" + courseCode + "', name='" + courseName + "', credits=" + creditHours + ", status=" + status + "}";
    }
}