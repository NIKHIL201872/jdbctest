package model;

import DAO.MySQL_DAO;
import DAO.Student_DAO;
import Exception.InvalidStudentDataException;

import java.sql.SQLException;
import java.util.Scanner;

public class Student_Driver {

    private static Student_DAO dao;
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        try {
            dao = new MySQL_DAO(null); // as per your constructor
        } catch (Exception e) {
            System.out.println("Database connection error: " + e.getMessage());
            return;
        }

        System.out.println("Welcome to Student Management System");

        boolean running = true;

        while (running) {

            printMenu();
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            try {

                switch (choice) {
                    case 1:
                        dao.insertStudent();
                        break;

                    case 2:
                        dao.readStudent();
                        break;

                    case 3:
                        dao.updateStudent();
                        break;

                    case 4:
                        
                        dao.deleteStudent();
                        break;

                    case 5:
                        running = false;
                        System.out.println("Goodbye!");
                        break;

                    default:
                        System.out.println("Invalid choice.");
                }

            } catch (SQLException e) {
                System.out.println("SQL Error: " + e.getMessage());
            }
        }

        sc.close();
    }

    private static void printMenu() {
        System.out.println("\n------ MENU ------");
        System.out.println("1. Insert Student");
        System.out.println("2. View Students");
        System.out.println("3. Update Email");
        System.out.println("4. Delete Student");
        System.out.println("5. Exit");
        System.out.println("------------------");
    }
}