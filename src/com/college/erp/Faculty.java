package com.college.erp;

import java.util.ArrayList;

public class Faculty extends Person {

    private ArrayList<Course> coursesTaught;

    public Faculty(int id, String name, Department department) {
        super(id, name, department);
        this.coursesTaught = new ArrayList<>();
    }

    public void assignCourse(Course course) {
        coursesTaught.add(course);
        course.assignFaculty(this);
    }

    @Override
    public void displayInfo() {
        System.out.println("Faculty ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Department: " + department.getName());
        System.out.println("Courses Taught:");
        for (Course c : coursesTaught) {
            System.out.println("  - " + c.getCourseName());
        }
        System.out.println("---------------------------");
    }
}
