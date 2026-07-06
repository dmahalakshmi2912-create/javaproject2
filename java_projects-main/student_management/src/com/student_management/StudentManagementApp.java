package com.student_management;

import java.io.*;
import java.util.Scanner;

public class StudentManagementApp {
    private static final String FILE_NAME = "students.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add New Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Search Student by Roll No");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Clear the scanner buffer

            switch (choice) {
                case 1:
                    addStudent(scanner);
                    break;
                case 2:
                    displayAllStudents();
                    break;
                case 3:
                    searchStudent(scanner);
                    break;
                case 4:
                    System.out.println("Exiting System. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice! Please select a valid option.");
            }
        } while (choice != 4);

        scanner.close();
    }

    // 1. Write Operation: Appends a student record to the text file
    private static void addStudent(Scanner scanner) {
        System.out.println("\n--- Add Student Record ---");
        System.out.print("Enter Roll Number: ");
        String rollNo = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Department: ");
        String dept = scanner.nextLine();
        System.out.print("Enter GPA: ");
        String gpa = scanner.nextLine();

        Student student = new Student(rollNo, name, dept, gpa);

        // 'true' structural flag enables file appending instead of overwriting
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, true))) {
            writer.write(student.toString());
            writer.newLine();
            System.out.println("✔ Student record saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving record: " + e.getMessage());
        }
    }

    // 2. Read Operation: Reads and cleanly formats all records from the file
    private static void displayAllStudents() {
        System.out.println("\n--- Registered Students ---");
        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            System.out.println("No student records found. File is empty.");
            return;
        }

        System.out.printf("%-12s %-20s %-15s %-6s\n", "Roll No", "Name", "Department", "GPA");
        System.out.println("---------------------------------------------------------");

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    System.out.printf("%-12s %-20s %-15s %-6s\n", data[0], data[1], data[2], data[3]);
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading records: " + e.getMessage());
        }
    }

    // 3. Search Operation: Iterates line-by-line to match a specific record key
    private static void searchStudent(Scanner scanner) {
        System.out.print("\nEnter Roll Number to search: ");
        String searchRoll = scanner.nextLine();
        File file = new File(FILE_NAME);

        if (!file.exists() || file.length() == 0) {
            System.out.println("Database file empty. No records to search.");
            return;
        }

        boolean found = false;
        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4 && data[0].trim().equalsIgnoreCase(searchRoll.trim())) {
                    System.out.println("\n✔ Record Found:");
                    System.out.println("Roll Number: " + data[0]);
                    System.out.println("Name       : " + data[1]);
                    System.out.println("Department : " + data[2]);
                    System.out.println("GPA        : " + data[3]);
                    found = true;
                    break;
                }
            }
            if (!found) {
                System.out.println("❌ Student with Roll Number '" + searchRoll + "' not found.");
            }
        } catch (IOException e) {
            System.out.println("Error searching file: " + e.getMessage());
        }
    }
}