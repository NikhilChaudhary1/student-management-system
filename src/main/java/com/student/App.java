package com.student;

import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Main class to run the Student Info System
 * with an interactive console menu.
 */
public class App {

    // We make these class-level fields so all methods can access them
    private static final Scanner scanner = new Scanner(System.in);
    private static final StudentDAO studentDAO = new StudentDAO();

    public static void main(String[] args) {
        System.out.println("Student Information System starting...");

        while (true) {
            printMenu();
            try {
                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (choice) {
                    case 1:
                        addNewStudent();
                        break;
                    case 2:
                        viewAllStudents();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        deleteStudent();
                        break;
                    case 5:
                        System.out.println("Exiting application...");
                        scanner.close();
                        return; // Exit the main method
                    default:
                        System.out.println("Invalid choice. Please enter a number between 1 and 5.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number.");
                scanner.nextLine(); // Clear the bad input
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--- Student Management Menu ---");
        System.out.println("1. Add a new student");
        System.out.println("2. View all students");
        System.out.println("3. Update a student's GPA");
        System.out.println("4. Delete a student");
        System.out.println("5. Exit");
        System.out.print("Enter your choice: ");
    }

    private static void addNewStudent() {
        try {
            System.out.print("Enter student name: ");
            String name = scanner.nextLine();
            System.out.print("Enter student major: ");
            String major = scanner.nextLine();
            System.out.print("Enter student GPA: ");
            double gpa = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            Student student = new Student(name, major, gpa);
            studentDAO.addStudent(student);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input for GPA. Please enter a number.");
            scanner.nextLine(); // Clear the bad input
        }
    }

    private static void viewAllStudents() {
        System.out.println("\n--- Listing All Students ---");
        List<Student> students = studentDAO.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        for (Student s : students) {
            System.out.println(s);
        }
    }

    private static void updateStudent() {
        try {
            System.out.print("Enter the ID of the student to update: ");
            int id = scanner.nextInt();
            System.out.print("Enter the new GPA: ");
            double newGpa = scanner.nextDouble();
            scanner.nextLine(); // Consume newline

            studentDAO.updateStudentGpa(id, newGpa);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter numbers for ID and GPA.");
            scanner.nextLine(); // Clear the bad input
        }
    }

    private static void deleteStudent() {
        try {
            System.out.print("Enter the ID of the student to delete: ");
            int id = scanner.nextInt();
            scanner.nextLine(); // Consume newline

            studentDAO.deleteStudent(id);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a number for ID.");
            scanner.nextLine(); // Clear the bad input
        }
    }
}