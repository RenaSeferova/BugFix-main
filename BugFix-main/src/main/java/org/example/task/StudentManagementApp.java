package org.example.task;

import java.util.Scanner;

public class StudentManagementApp {
    public static void main(String args[]) {
        Scanner scanner = new Scanner(System.in);
        int numStudents = scanner.nextInt();
        scanner.nextLine();
        Student[] students = new Student[numStudents];

        int i = 0;
        while (i < numStudents) {
            System.out.println("Enter name for student " + (i + 1) + ": ");
            String name = scanner.nextLine();
            scanner.nextInt();
            scanner.nextLine();
            System.out.println("Enter age for student " + (i + 1) + ": ");
            int age = scanner.nextInt();
            scanner.nextLine();

            System.out.println("How many grades to enter for this student?");
            int numGrades = scanner.nextInt();
            scanner.nextLine();
            double[] grades = new double[numGrades];
            int g = 0;
            do {
                System.out.println("Enter grade #" + (g + 1) + ": ");
                grades[g] = scanner.nextDouble();
                g++;
            } while (g < numGrades);

            // BUG: missing parameter assignment properly
            students[i] = new Student(name, age, grades);

            i++;
        }

        // Display info
        System.out.println("\n--- STUDENT INFO ---");
        for (Student s : students) {
            if(s !=  null)
            s.printInfo();
        }

        // Find top student (conditional logic)
        double highest = -1;
        String topStudent = "";
        for (int j = 0; j < students.length; j++) {
            if (students[j].getAverageGrade() > highest) {
                highest = students[j].getAverageGrade();
                topStudent = students[j].getName();
            } else if (students[j].getAverageGrade() == highest) {
                // BUG: doesn't handle tie properly
                topStudent += " & " + students[j].getName();
            }
        }

        System.out.println("Top student: " + topStudent + " with average " + highest);
    }
}
