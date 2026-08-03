import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

/**
 * Student Management System
 * -----------------------------------
 * A small console-based project that demonstrates Java Collections.
 * Data is stored ONLY in memory using a LinkedHashMap<Integer, Student>,
 * where the key is the roll number (unique ID) and the value is a
 * Student object. LinkedHashMap is chosen because it preserves the
 * insertion order of students, unlike a plain HashMap.
 */
public class StudentManagementSystem {

    // ---------- Student model ----------
    static class Student {
        int rollNo;
        String name;
        int age;
        String course;
        double marks;

        Student(int rollNo, String name, int age, String course, double marks) {
            this.rollNo = rollNo;
            this.name = name;
            this.age = age;
            this.course = course;
            this.marks = marks;
        }

        @Override
        public String toString() {
            return String.format("%-6d %-15s %-5d %-12s %-6.2f",
                    rollNo, name, age, course, marks);
        }
    }

    // ---------- In-memory data store ----------
    // LinkedHashMap keeps students in the order they were added.
    private static final LinkedHashMap<Integer, Student> studentMap = new LinkedHashMap<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean running = true;

        System.out.println("=====================================");
        System.out.println(" STUDENT MANAGEMENT SYSTEM (LinkedHashMap)");
        System.out.println("=====================================");

        while (running) {
            printMenu();
            int choice = readInt("Enter your choice: ");

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> searchStudent();
                case 4 -> updateStudent();
                case 5 -> deleteStudent();
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice! Please try again.\n");
            }
        }
        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n----------- MENU -----------");
        System.out.println("1. Add Student");
        System.out.println("2. View All Students");
        System.out.println("3. Search Student by Roll No");
        System.out.println("4. Update Student");
        System.out.println("5. Delete Student");
        System.out.println("6. Exit");
        System.out.println("-----------------------------");
    }

    // ---------- CRUD operations ----------

    private static void addStudent() {
        int rollNo = readInt("Enter Roll No: ");
        if (studentMap.containsKey(rollNo)) {
            System.out.println("A student with this roll no already exists!");
            return;
        }
        System.out.print("Enter Name: ");
        String name = sc.next();
        int age = readInt("Enter Age: ");
        System.out.print("Enter Course: ");
        String course = sc.next();
        double marks = readDouble("Enter Marks: ");

        Student student = new Student(rollNo, name, age, course, marks);
        studentMap.put(rollNo, student); // insertion order preserved
        System.out.println("Student added successfully!");
    }

    private static void viewAllStudents() {
        if (studentMap.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\nRollNo Name            Age   Course       Marks");
        System.out.println("-----------------------------------------------------");
        // Iterating a LinkedHashMap returns entries in insertion order
        for (Map.Entry<Integer, Student> entry : studentMap.entrySet()) {
            System.out.println(entry.getValue());
        }
    }

    private static void searchStudent() {
        int rollNo = readInt("Enter Roll No to search: ");
        Student student = studentMap.get(rollNo);
        if (student == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("Student Found:");
            System.out.println("RollNo Name            Age   Course       Marks");
            System.out.println("-----------------------------------------------------");
            System.out.println(student);
        }
    }

    private static void updateStudent() {
        int rollNo = readInt("Enter Roll No to update: ");
        Student student = studentMap.get(rollNo);
        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter new Name (" + student.name + "): ");
        student.name = sc.next();
        student.age = readInt("Enter new Age (" + student.age + "): ");
        System.out.print("Enter new Course (" + student.course + "): ");
        student.course = sc.next();
        student.marks = readDouble("Enter new Marks (" + student.marks + "): ");

        // Put back to reinforce that the map now holds the updated object
        studentMap.put(rollNo, student);
        System.out.println("Student updated successfully!");
    }

    private static void deleteStudent() {
        int rollNo = readInt("Enter Roll No to delete: ");
        Student removed = studentMap.remove(rollNo);
        if (removed == null) {
            System.out.println("Student not found!");
        } else {
            System.out.println("Student deleted successfully!");
        }
    }

    // ---------- Input helpers (basic validation) ----------

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        return sc.nextInt();
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        while (!sc.hasNextDouble()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        return sc.nextDouble();
    }
}
