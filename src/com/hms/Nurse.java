package com.hms;

public class Nurse extends Staff {

    private double nightShiftAllowance;

    public Nurse(String name, int id, double baseSalary, double nightShiftAllowance) {
        super(name, id, baseSalary);
        this.nightShiftAllowance = nightShiftAllowance;
    }

    @Override
    public double calculateSalary() {
        return baseSalary + nightShiftAllowance;
    }

    @Override
    public void displayInfo() {
        System.out.println("Nurse Name: " + getName());
        System.out.println("ID: " + getId());
        System.out.println("Salary: " + calculateSalary());
        System.out.println("-----------------------");
    }
}