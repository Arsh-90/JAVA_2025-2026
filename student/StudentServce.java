package com.student.service;

import java.io.*;
import com.student.model.Student;
import com.student.util.InvalidMarksException;

public class StudentService {

    String fileName = "students.txt";

    public void addStudent(Student s) throws InvalidMarksException {

        if (s.getMarks() > 100 || s.getMarks() < 0) {
            throw new InvalidMarksException("Marks must be between 0 and 100");
        }

        try {
            FileWriter fw = new FileWriter(fileName, true);
            fw.write(s.toString() + "\n");
            fw.close();
            System.out.println("Student Added Successfully");

        } catch (IOException e) {
            System.out.println("Error writing to file");
        }
    }

    public void displayStudents() {

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            System.out.println("Student Records:");

            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }

            br.close();

        } catch (FileNotFoundException e) {
            System.out.println("File not found");

        } catch (IOException e) {
            System.out.println("Error reading file");
        }
    }
}