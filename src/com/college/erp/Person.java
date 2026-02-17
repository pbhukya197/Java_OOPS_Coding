package com.college.erp;

public abstract class Person {

    private int id;
    private String name;
    protected Department department;

    public Person(int id, String name, Department department) {
        this.id = id;
        this.name = name;
        this.department = department;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Department getDepartment() {
        return department;
    }

    // Common behavior
    public abstract void displayInfo();
}
