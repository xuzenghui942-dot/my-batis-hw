package com.assignment.student;

import java.io.PrintStream;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private final StudentService studentService;
    private final Scanner scanner;
    private final PrintStream out;

    public Main(StudentService studentService, Scanner scanner, PrintStream out) {
        this.studentService = studentService;
        this.scanner = scanner;
        this.out = out;
    }

    public static void main(String[] args) {
        StudentService service = createDefaultService();
        Main program = new Main(service, new Scanner(System.in), System.out);
        program.run();
    }

    static StudentService createDefaultService() {
        StudentService service = new StudentServiceImpl();
        service.insertStudent(new Student("John", "Delhi", LocalDate.of(2000, 1, 1), "A", "MALE"));
        return service;
    }

    public void run() {
        boolean running = true;
        while (running) {
            printMenu();
            Integer choice = readInt("Enter choice: ");
            if (choice == null) {
                return;
            }

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> viewAllStudents();
                case 3 -> updateStudent();
                case 4 -> deleteStudent();
                case 5 -> running = false;
                default -> out.println("Invalid choice. Please choose 1-5.");
            }
        }
    }

    private void printMenu() {
        out.println("===== STUDENT MANAGEMENT SYSTEM =====");
        out.println("1. Add Student");
        out.println("2. View All Students");
        out.println("3. Update Student");
        out.println("4. Delete Student");
        out.println("5. Exit");
    }

    private void addStudent() {
        String name = readRequiredText("Enter Name: ");
        String address = readRequiredText("Enter Address: ");
        LocalDate dob = readDate("Enter DOB (yyyy-MM-dd): ");
        String grade = readRequiredText("Enter Grade: ");
        String gender = readGender("Enter Gender (MALE/FEMALE): ");

        studentService.insertStudent(new Student(name, address, dob, grade, gender));
        out.println("Student Added!");
        waitForEnter();
    }

    private void viewAllStudents() {
        List<Student> students = studentService.getAllStudents();

        out.printf("%-6s %-15s %-15s %-14s %-9s %-10s%n", "ID", "Name", "Address", "DOB", "Grade", "Gender");
        out.println("--------------------------------------------------------------------------");
        if (students.isEmpty()) {
            out.println("No students found.");
        } else {
            for (Student student : students) {
                out.printf("%-6d %-15s %-15s %-14s %-9s %-10s%n",
                        student.getRollNo(),
                        student.getName(),
                        student.getAddress(),
                        student.getDob(),
                        student.getGrade(),
                        student.getGender());
            }
        }
        waitForEnter();
    }

    private void updateStudent() {
        Integer rollNo = readInt("Enter Roll No to Update: ");
        if (rollNo == null) {
            return;
        }

        Student existing = studentService.getStudentByRollNumber(rollNo);
        if (existing == null) {
            out.println("Student not found.");
            waitForEnter();
            return;
        }

        String name = readRequiredText("Enter New Name: ");
        String address = readRequiredText("Enter New Address: ");
        LocalDate dob = readDate("Enter DOB (yyyy-MM-dd): ");
        String grade = readRequiredText("Enter New Grade: ");
        String gender = readGender("Enter Gender (MALE/FEMALE): ");

        studentService.updateStudent(new Student(rollNo, name, address, dob, grade, gender));
        out.println("Student Updated!");
        waitForEnter();
    }

    private void deleteStudent() {
        Integer rollNo = readInt("Enter Roll No to Delete: ");
        if (rollNo == null) {
            return;
        }

        Student existing = studentService.getStudentByRollNumber(rollNo);
        if (existing == null) {
            out.println("Student not found.");
            waitForEnter();
            return;
        }

        studentService.deleteStudent(rollNo);
        out.println("Student Deleted!");
        waitForEnter();
    }

    private Integer readInt(String prompt) {
        while (true) {
            out.print(prompt);
            if (!scanner.hasNextLine()) {
                return null;
            }
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException e) {
                out.println("Invalid number. Try again.");
            }
        }
    }

    private String readRequiredText(String prompt) {
        while (true) {
            out.print(prompt);
            if (!scanner.hasNextLine()) {
                return "";
            }
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            out.println("Value cannot be empty. Try again.");
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            String value = readRequiredText(prompt);
            try {
                return LocalDate.parse(value);
            } catch (DateTimeParseException e) {
                out.println("Invalid date. Please use yyyy-MM-dd.");
            }
        }
    }

    private String readGender(String prompt) {
        while (true) {
            String value = readRequiredText(prompt).toUpperCase();
            if ("MALE".equals(value) || "FEMALE".equals(value)) {
                return value;
            }
            out.println("Gender must be MALE or FEMALE.");
        }
    }

    private void waitForEnter() {
        out.println();
        out.print("-> Press ENTER to go back to menu...");
        if (scanner.hasNextLine()) {
            scanner.nextLine();
        }
        out.println();
    }
}
