
package com.studentmanagement;

import java.util.ArrayList;
import java.util.Scanner;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.FileReader;

public class StudentManagementSystem {

    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        loadStudents();

        while (true) {

            System.out.println("\n===== STUDENT MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Search Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Update Student");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                addStudent();
            }
            else if (choice == 2) {
                viewStudents();
            }
            else if (choice == 3) {
                searchStudent();
            }
            else if (choice == 4) {
                deleteStudent();
            }
            else if (choice == 5) {
                updateStudent();
            }
            else if (choice == 6) {
                System.out.println("Thank you for using Student Management System!");
                break;
            }
            else {
                System.out.println("Invalid choice! Please try again.");
            }
        }

        sc.close();
    }

    // Add Student
    public static void addStudent() {

        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Student Age: ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Course: ");
        String course = sc.nextLine();

        Student s = new Student(id, name, age, course);

        students.add(s);

        saveStudents();

        System.out.println("Student added successfully!");
    }

    // View Students
    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("No students found!");
            return;
        }

        System.out.println("\n===== STUDENT DETAILS =====");

        for (Student s : students) {

            System.out.println("ID: " + s.id);
            System.out.println("Name: " + s.name);
            System.out.println("Age: " + s.age);
            System.out.println("Course: " + s.course);
            System.out.println("----------------------");
        }
    }

    // Search Student
    public static void searchStudent() {

        System.out.print("Enter Student ID to search: ");
        int searchId = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.id == searchId) {

                System.out.println("\n===== STUDENT FOUND =====");
                System.out.println("ID: " + s.id);
                System.out.println("Name: " + s.name);
                System.out.println("Age: " + s.age);
                System.out.println("Course: " + s.course);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Delete Student
    public static void deleteStudent() {

        System.out.print("Enter Student ID to delete: ");
        int deleteId = sc.nextInt();

        boolean found = false;

        for (int i = 0; i < students.size(); i++) {

            if (students.get(i).id == deleteId) {

                students.remove(i);

                saveStudents();

                System.out.println("Student deleted successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Update Student
    public static void updateStudent() {

        System.out.print("Enter Student ID to update: ");
        int updateId = sc.nextInt();

        boolean found = false;

        for (Student s : students) {

            if (s.id == updateId) {

                sc.nextLine();

                System.out.print("Enter New Name: ");
                s.name = sc.nextLine();

                System.out.print("Enter New Age: ");
                s.age = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter New Course: ");
                s.course = sc.nextLine();

                saveStudents();

                System.out.println("Student details updated successfully!");

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }

    // Save Students to File
    public static void saveStudents() {
    	//System.out.println(new java.io.File("students.txt").getAbsolutePath());

        try (BufferedWriter bw =
                new BufferedWriter(new FileWriter("students.txt"))) {

            for (Student s : students) {

                bw.write(s.id + "," + s.name + "," + s.age + "," + s.course);
                bw.newLine();
            }

            System.out.println("Student records saved successfully!");

        }
        catch (IOException e) {

            System.out.println("Error saving student records!");
        }
    }

    // Load Students from File
    public static void loadStudents() {

        try (BufferedReader br =
                new BufferedReader(new FileReader("students.txt"))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",", -1);

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                int age = Integer.parseInt(data[2]);
                String course = data[3];

                Student s = new Student(id, name, age, course);

                students.add(s);
            }

            System.out.println("Student records loaded successfully!");

        }
        catch (IOException e) {

            System.out.println("No previous student records found.");
        }
        catch (RuntimeException e) {

            System.out.println("Some student records could not be loaded.");
        }
    }
}
