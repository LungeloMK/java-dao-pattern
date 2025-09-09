package daoapp;

import za.ac.tut.bl.StudentDB;
import za.ac.tut.entity.Student;
import java.util.List;
import java.util.Scanner;
import java.sql.SQLException;

public class DAOApp {
    
    private static Scanner scanner = new Scanner(System.in);
    private static StudentDB studentDB;
    
    public static void main(String[] args) {
        try {
            // Initialize the database connection
            studentDB = new StudentDB(
                "jdbc:derby://localhost:1527/StudentsDB", 
                "app", 
                "123"
            );
            
            System.out.println("Java DB Database Process X | DAOApp (run) #5");
            
            int choice;
            do {
                displayMenu();
                choice = getIntInput("Your choice: ");
                
                switch (choice) {
                    case 1:
                        addStudent();
                        break;
                    case 2:
                        deleteStudent();
                        break;
                    case 3:
                        updateStudent();
                        break;
                    case 4:
                        getStudent();
                        break;
                    case 5:
                        getAllStudents();
                        break;
                    case 6:
                        System.out.println("Exiting...");
                        break;
                    default:
                        System.out.println("Invalid choice. Please try again.");
                }
                
                System.out.println();
            } while (choice != 6);
            
        } catch (SQLException e) {
            System.err.println("Database connection error: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        } finally {
            scanner.close();
        }
    }
    
    private static void displayMenu() {
        System.out.println("Please select one of the following options:");
        System.out.println("1 - add student");
        System.out.println("2 - delete student");
        System.out.println("3 - update student");
        System.out.println("4 - get student");
        System.out.println("5 - get all students");
        System.out.println("6 - exit");
        System.out.println();
    }
    
    private static void addStudent() {
        System.out.print("Please enter student number: ");
        int studNum = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.print("Please enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Please enter student surname: ");
        String surname = scanner.nextLine();
        
        Student student = new Student(studNum, name, surname);
        if (studentDB.add(student)) {
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Failed to add student.");
        }
    }
    
    private static void deleteStudent() {
        System.out.print("Please enter student number: ");
        int studNum = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        // We only need the student number for deletion
        Student student = new Student(studNum, null, null);
        if (studentDB.delete(student)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Failed to delete student.");
        }
    }
    
    private static void updateStudent() {
        System.out.print("Please enter student number: ");
        int studNum = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        System.out.print("Please enter student name: ");
        String name = scanner.nextLine();
        
        System.out.print("Please enter student surname: ");
        String surname = scanner.nextLine();
        
        Student student = new Student(studNum, name, surname);
        if (studentDB.update(student)) {
            System.out.println("Student updated successfully!");
        } else {
            System.out.println("Failed to update student.");
        }
    }
    
    private static void getStudent() {
        System.out.print("Please enter student number: ");
        int studNum = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        
        Student student = studentDB.get(studNum);
        if (student != null) {
            System.out.println("(" + student.getStudNum() + "," + 
                              student.getName() + "," + 
                              student.getSurname() + ")");
        } else {
            System.out.println("Student not found.");
        }
    }
    
    private static void getAllStudents() {
        List<Student> students = studentDB.getAll();
        if (students != null && !students.isEmpty()) {
            System.out.print("[");
            for (int i = 0; i < students.size(); i++) {
                Student student = students.get(i);
                System.out.print("(" + student.getStudNum() + "," + 
                                student.getName() + "," + 
                                student.getSurname() + ")");
                if (i < students.size() - 1) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        } else {
            System.out.println("No students found.");
        }
    }
    
    private static int getIntInput(String prompt) {
        System.out.print(prompt);
        while (!scanner.hasNextInt()) {
            System.out.println("Please enter a valid number.");
            scanner.next(); // Clear invalid input
            System.out.print(prompt);
        }
        int input = scanner.nextInt();
        scanner.nextLine(); // Consume newline
        return input;
    }
}
