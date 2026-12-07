package com.assignmenttwo;

import com.assignmenttwo.db.StudentDAO;
import com.assignmenttwo.demo.LambdaStreamDemo;
import com.assignmenttwo.demo.ProducerConsumerDemo;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        StudentDAO studentDAO = new StudentDAO();

        while (true) {
            System.out.println("\n===== ASSIGNMENT TWO: JAVA PROGRAMMING =====");
            System.out.println("1. Insert Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Lambda Expressions and Stream API");
            System.out.println("6. Producer-Consumer Thread Demo");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt(scanner);

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter age: ");
                    int age = readInt(scanner);
                    System.out.print("Enter course: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter marks: ");
                    double marks = readDouble(scanner);
                    studentDAO.addStudent(new Student(0, name, age, course, marks));
                }
                case 2 -> studentDAO.displayStudents();
                case 3 -> {
                    System.out.print("Enter student ID to update: ");
                    int id = readInt(scanner);
                    System.out.print("Enter new name: ");
                    String name = scanner.nextLine();
                    System.out.print("Enter new age: ");
                    int age = readInt(scanner);
                    System.out.print("Enter new course: ");
                    String course = scanner.nextLine();
                    System.out.print("Enter new marks: ");
                    double marks = readDouble(scanner);
                    studentDAO.updateStudent(new Student(id, name, age, course, marks));
                }
                case 4 -> {
                    System.out.print("Enter student ID to delete: ");
                    studentDAO.deleteStudent(readInt(scanner));
                }
                case 5 -> LambdaStreamDemo.run();
                case 6 -> ProducerConsumerDemo.run();
                case 0 -> {
                    System.out.println("Exiting Assignment Two.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private static int readInt(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            System.out.print("Enter a valid integer: ");
            scanner.next();
        }
        int value = scanner.nextInt();
        scanner.nextLine();
        return value;
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.print("Enter a valid number: ");
            scanner.next();
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }
}
