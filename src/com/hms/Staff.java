package com.hms;

public abstract class Staff {

    // Encapsulation
    private String name;
    private int id;
    protected double baseSalary;

    public Staff(String name, int id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    // Getters
    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    // Abstract methods (Abstraction)
    public abstract double calculateSalary();
    public abstract void displayInfo();
}