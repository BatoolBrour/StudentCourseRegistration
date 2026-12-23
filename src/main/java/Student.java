import java.util.Objects;

/** Represents a student with an ID, full name, and email address. */
public class Student {
  private final String studentId;
  private String fullName;
  private String email;

  /**
   * Creates a student after validating the provided information.
   *
   * @param studentId the student's unique ID
   * @param fullName the student's full name
   * @param email the student's email address
   */
  public Student(String studentId, String fullName, String email) {
    this.studentId = requireNonBlank(studentId, "Student ID");
    setFullName(fullName);
    setEmail(email);
  }

  public String getStudentId() {
    return studentId;
  }

  public String getFullName() {
    return fullName;
  }

  public void setFullName(String fullName) {
    this.fullName = requireNonBlank(fullName, "Full name");
  }

  public String getEmail() {
    return email;
  }

  /**
   * Updates the student's email after validating its format.
   *
   * @param email the new email address
   * @throws IllegalArgumentException if the email is empty or invalid
   */
  public void setEmail(String email) {
    String cleanedEmail = requireNonBlank(email, "Email");
    if (!cleanedEmail.contains("@") || cleanedEmail.startsWith("@") || cleanedEmail.endsWith("@")) {
      throw new IllegalArgumentException("Email format is invalid.");
    }
    this.email = cleanedEmail;
  }

  private String requireNonBlank(String value, String fieldName) {
    if (value == null || value.trim().isEmpty()) {
      throw new IllegalArgumentException(fieldName + " cannot be empty.");
    }
    return value.trim();
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (!(o instanceof Student)) {
      return false;
    }
    Student other = (Student) o;
    return studentId.equalsIgnoreCase(other.studentId);
  }

  @Override
  public int hashCode() {
    return Objects.hash(studentId.toLowerCase());
  }

  @Override
  public String toString() {
    return "Student{id='" + studentId + "', name='" + fullName + "', email='" + email + "'}";
  }
}
