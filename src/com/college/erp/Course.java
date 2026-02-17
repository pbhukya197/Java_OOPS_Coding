package com.college.erp;

public class Course {

    private String courseCode;
    private String courseName;
    private int credits;
    private Faculty faculty;

    public Course(String courseCode, String courseName, int credits) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
    }

    public void assignFaculty(Faculty faculty) {
        this.faculty = faculty;
    }

    public String getCourseName() {
        return courseName;
    }

    public Faculty getFaculty() {
        return faculty;
    }
}
