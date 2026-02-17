package com.hms;

public class Doctor extends Staff {

    private double consultationBonus;

    public Doctor(String name, int id, double baseSalary, double consultationBonus) {
        super(name, id, baseSalary);
        this.consultationBonus = consultationBonus;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + consultationBonus;
    }

    @Override
    public void displayInfo() {
        System.out.println("Doctor Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Salary: " + calculateSalary());
        System.out.println("-----------------------");
    }
}