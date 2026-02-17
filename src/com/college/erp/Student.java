package com.college.erp;

import java.util.ArrayList;

public class Student extends Person {

    private int admissionYear;
    private ArrayList<Course> courses;
    private ArrayList<Integer> marks;

    public Student(int id, String name, int admissionYear, Department department) {
        super(id, name, department);
        this.admissionYear = admissionYear;
        this.courses = new ArrayList<>();
        this.marks = new ArrayList<>();
    }

    public void enrollCourse(Course course, int mark) {
        courses.add(course);
        marks.add(mark);
    }

    public double calculateAverage() {
        if (marks.isEmpty()) return 0.0;

        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        return (double) sum / marks.size();
    }

    public void changeDepartment(Department newDept) {
        this.department = newDept;
    }

    @Override
    public void displayInfo() {
        System.out.println("Student ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Admission Year: " + admissionYear);
        System.out.println("Department: " + department.getName());
        System.out.println("Courses:");
        for (Course c : courses) {
            System.out.println("  - " + c.getCourseName());
        }
        System.out.println("Average Marks: " + calculateAverage());
        System.out.println("---------------------------");
    }
}
