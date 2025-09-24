package app;

import model.Student;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class StudentManagementSystem {
    private final List<Student> students = new ArrayList<>();

    public StudentManagementSystem() {
        students.add(new Student(101, "Aarav", 88.5));
        students.add(new Student(102, "Isha", 92.0));
    }

    public static void main(String[] args) {
        printBanner();
        new StudentManagementSystem().run();
    }

    private static void printBanner() {
        System.out.println("===============================");
        System.out.println(AppInfo.APP_NAME + " v" + AppInfo.VERSION);
        System.out.println("Author: " + AppInfo.AUTHOR);
        System.out.println("===============================");
    }

    private void run() {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;
        while (!exit) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1":
                    addStudent(scanner);
                    break;
                case "2":
                    viewStudents();
                    break;
                case "3":
                    updateStudent(scanner);
                    break;
                case "4":
                    deleteStudent(scanner);
                    break;
                case "5":
                    exit = true;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.\n");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n=== Student Record Management ===");
        System.out.println("1. Add Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Student");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
    }

    private void addStudent(Scanner scanner) {
        try {
            System.out.print("Enter ID: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            if (findById(id).isPresent()) {
                System.out.println("ID already exists.");
                return;
            }
            System.out.print("Enter name: ");
            String name = scanner.nextLine().trim();
            System.out.print("Enter marks: ");
            double marks = Double.parseDouble(scanner.nextLine().trim());
            students.add(new Student(id, name, marks));
            System.out.println("Student added.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid number input.");
        }
    }

    private void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        System.out.println("\n-- Students --");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    private void updateStudent(Scanner scanner) {
        try {
            System.out.print("Enter ID to update: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Student> match = findById(id);
            if (match.isEmpty()) {
                System.out.println("Student not found.");
                return;
            }
            Student s = match.get();
            System.out.print("New name (blank to keep): ");
            String name = scanner.nextLine();
            if (!name.trim().isEmpty()) s.setName(name.trim());
            System.out.print("New marks (blank to keep): ");
            String marksInput = scanner.nextLine();
            if (!marksInput.trim().isEmpty()) {
                try {
                    s.setMarks(Double.parseDouble(marksInput.trim()));
                } catch (NumberFormatException e) {
                    System.out.println("Invalid marks. Keeping old value.");
                }
            }
            System.out.println("Student updated.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private void deleteStudent(Scanner scanner) {
        try {
            System.out.print("Enter ID to delete: ");
            int id = Integer.parseInt(scanner.nextLine().trim());
            Optional<Student> match = findById(id);
            if (match.isEmpty()) {
                System.out.println("Student not found.");
                return;
            }
            students.remove(match.get());
            System.out.println("Student deleted.");
        } catch (NumberFormatException e) {
            System.out.println("Invalid input.");
        }
    }

    private Optional<Student> findById(int id) {
        return students.stream().filter(s -> s.getId() == id).findFirst();
    }
}