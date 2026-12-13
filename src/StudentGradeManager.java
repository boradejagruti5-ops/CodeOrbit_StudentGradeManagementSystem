import com.Student.GradeManagementSystem.InputHelper;
import com.Student.GradeManagementSystem.ReportPrinter;
import com.Student.GradeManagementSystem.Student;
import com.Student.GradeManagementSystem.StudentManager;

/**
 * Main entry point of the Student Grade Management System.
 * Controls application flow and handles menu-based operations.
 */
public class StudentGradeManager {

    public static void main(String[] args) {
        // Create objects required for application operations.
        StudentManager manager = new StudentManager();
        InputHelper input = new InputHelper();
        ReportPrinter printer = new ReportPrinter();

        // Continuously display the menu until the user exits.
        while (true) {
            printMenu();
            // Accept a valid menu choice between 1 and 6.
            int choice = input.readInt("Enter your choice: ", 1, 6);
            System.out.println();

            // Perform the operation selected by the user.
            switch (choice) {
                case 1:
                    // Add a new student record.
                    addStudent(manager, input);
                    break;
                case 2:
                    // Display all existing student records.
                    if (manager.isEmpty()) {
                        System.out.println("No students recorded yet.");
                    } else {
                        printer.printTable(manager.getAllStudents());
                    }
                    break;
                case 3:
                    // Update marks of an existing student.
                    updateMarks(manager, input);
                    break;
                case 4:
                    // Remove a student record.
                    removeStudent(manager, input);
                    break;
                case 5:
                    // Generate the student performance report.
                    printer.printReport(manager);
                    break;
                case 6:
                    // Terminate the application.
                    System.out.println("Goodbye!");
                    return;
            }
        }
    }

    // Displays the available application operations.
    private static void printMenu() {
        System.out.println("\n==============================");
        System.out.println("  STUDENT GRADE MANAGEMENT");
        System.out.println("==============================");
        System.out.println("1. Add student");
        System.out.println("2. View all students");
        System.out.println("3. Update student marks");
        System.out.println("4. Remove student");
        System.out.println("5. Summary report");
        System.out.println("6. Exit");
        System.out.println("------------------------------");
    }

    /**
     * Accepts student details and adds a new student record.
     * Prevents duplicate student names.
     */
    private static void addStudent(StudentManager manager, InputHelper input) {
        String name = input.readNonEmptyString("Student name: ");
        // Check whether a student with the same name already exists.
        if (manager.findByName(name) != null) {
            System.out.println("A student with that name already exists.");
            return;
        }
        // Accept marks within the valid range.
        double marks = input.readDouble("Marks (0-100): ", 0, 100);
        // Create and store a new Student object.
        manager.addStudent(new Student(name, marks));
        System.out.println("Added " + name + ".");
    }

    /**
     * Searches for a student and updates their marks.
     */
    private static void updateMarks(StudentManager manager, InputHelper input) {
        String name = input.readNonEmptyString("Student name to update: ");
        // Find the student using their name.
        Student s = manager.findByName(name);
        if (s == null) {
            System.out.println("Student not found.");
            return;
        }
        // Update marks after validating the new value.
        s.setMarks(input.readDouble("New marks (0-100): ", 0, 100));
        System.out.println("Marks updated for " + s.getName() + ".");
    }

    /**
     * Searches for a student and removes their record.
     */
    private static void removeStudent(StudentManager manager, InputHelper input) {
        String name = input.readNonEmptyString("Student name to remove: ");
        // Remove the student and display the operation result.
        if (manager.removeStudent(name)) {
            System.out.println("Removed " + name + ".");
        } else {
            System.out.println("Student not found.");
        }
    }
}