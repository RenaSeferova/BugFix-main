package org.example.task;

public class Student {
    private String name;
    private int age;
    private double[] grades;


    public Student() {
        name = "Unknown";
        age = 0;
        grades = new double[0];


    }

    public double[] getGrades() {
        return grades;
    }

    public void setGrades(double[] grades) {
        this.grades = grades;
    }

    // Parameterized constructor
    public Student(String name, int age, double[] grades) {
        this.name = name;
        this.age = age;
        this.grades = grades;
    }

    // Encapsulation - getters and setters
    public String getName() {
        return name;
    }

    public void setName(String n) {
        name = n;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int a) {
    if (a < 0) {
        System.out.println("Age cannot be negative");
    } else {
        age = a;
    }
}

    public double getAverageGrade() {
        double sum = 0;
        for (int i = 0; i < grades.length; i++) {
            sum += grades[i];
        }
        return sum / grades.length;
    }

    public void printInfo() {
        System.out.println("Student Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Average Grade: " + getAverageGrade());
    }
}
