package com.student;

import java.util.Scanner;
import com.student.model.Student;
import com.student.service.StudentService;
import com.student.util.InvalidMarksException;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentService service = new StudentService();

        try {

            System.out.print("Enter Student ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Marks: ");
            int marks = sc.nextInt();

            Student s = new Student(id, name, marks);

            service.addStudent(s);
            service.displayStudents();

        } catch (InvalidMarksException e) {
            System.out.println("Exception: " + e.getMessage());
        }

        sc.close();
    }
}