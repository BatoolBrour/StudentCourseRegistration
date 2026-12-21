import java.util.List;
import java.util.Scanner;

public class Main {
    private static final CourseManager manager = new CourseManager();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAdminMenu();
                    break;
                case "2":
                    handleStudentMenu();
                    break;
                case "3":
                    running = false;
                    System.out.println("Exiting system. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please enter 1, 2, or 3.");
            }
        }
    }

    private static void printMainMenu() {
        System.out.println("\n=== Student Course Registration System ===");
        System.out.println("1. Administrator Menu");
        System.out.println("2. Student Menu");
        System.out.println("3. Exit");
        System.out.print("Choose an option: ");
    }

    private static void handleAdminMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Administrator Menu ---");
            System.out.println("1. Add a Student");
            System.out.println("2. Add a Course");
            System.out.println("3. Back to Main Menu");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudentFlow();
                    break;
                case "2":
                    addCourseFlow();
                    break;
                case "3":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void handleStudentMenu() {
        boolean back = false;

        while (!back) {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Display Available Courses");
            System.out.println("2. Register in a Course");
            System.out.println("3. View Registered Courses");
            System.out.println("4. Back to Main Menu");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    displayAvailableCoursesFlow();
                    break;
                case "2":
                    registerStudentFlow();
                    break;
                case "3":
                    viewRegisteredCoursesFlow();
                    break;
                case "4":
                    back = true;
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static void addStudentFlow() {
        System.out.print("Enter Student ID: ");
        String id = scanner.nextLine();

        System.out.print("Enter Full Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.println(manager.addStudent(id, name, email));
    }

    private static void addCourseFlow() {
        System.out.print("Enter Course Code: ");
        String code = scanner.nextLine();

        System.out.print("Enter Course Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Credit Hours: ");
        int credits;
        try {
            credits = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Error: Credit hours must be a valid integer.");
            return;
        }

        System.out.print("Is the course available? (y/n): ");
        String availInput = scanner.nextLine().trim().toLowerCase();
        boolean available = availInput.equals("y") || availInput.equals("yes") || availInput.equals("true");

        System.out.println(manager.addCourse(code, name, credits, available));
    }

    private static void displayAvailableCoursesFlow() {
        List<Course> available = manager.getAvailableCourses();
        if (available.isEmpty()) {
            System.out.println("No courses are currently available for registration.");
            return;
        }

        System.out.println("\nAvailable Courses:");
        for (Course course : available) {
            System.out.println("- [" + course.getCourseCode() + "] " + course.getCourseName()
                    + " (" + course.getCreditHours() + " credits)");
        }
    }

    private static void registerStudentFlow() {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();

        System.out.print("Enter Course Code: ");
        String courseCode = scanner.nextLine();

        System.out.println(manager.registerStudentInCourse(studentId, courseCode));
    }

    private static void viewRegisteredCoursesFlow() {
        System.out.print("Enter Student ID: ");
        String studentId = scanner.nextLine();

        if (!manager.studentExists(studentId)) {
            System.out.println("Error: Student not found.");
            return;
        }

        List<Course> registered = manager.getRegisteredCourses(studentId);
        if (registered.isEmpty()) {
            System.out.println("No courses are registered for this student.");
            return;
        }

        System.out.println("\nRegistered Courses:");
        for (Course course : registered) {
            System.out.println("- [" + course.getCourseCode() + "] " + course.getCourseName()
                    + " (" + course.getCreditHours() + " credits)");
        }
    }
}