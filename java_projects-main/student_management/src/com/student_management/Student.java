package com.student_management;

public class Student {
    private String rollNo;
    private String name;
    private String department;
    private String gpa;

    // Constructor
    public Student(String rollNo, String name, String department, String gpa) {
        this.rollNo = rollNo;
        this.name = name;
        this.department = department;
        this.gpa = gpa;
    }

    // Formats the data into a comma-separated row for the text file
    @Override
    public String toString() {
        return rollNo + "," + name + "," + department + "," + gpa;
    }

    // Getters
    public String getRollNo() { return rollNo; }
    public String getName() { return name; }
    public String getDepartment() { return department; }
    public String getGpa() { return gpa; }
}