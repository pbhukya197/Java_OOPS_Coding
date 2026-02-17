package com.hms;

public class Main {

    public static void main(String[] args) {

        // Polymorphism: parent reference → child objects
        Staff staff1 = new Doctor("Dr.Bandeela Sujeeth Reddy", 101, 50000, 15000);
        Staff staff2 = new Nurse("Prashanthi", 201, 30000, 5000);

        staff1.displayInfo();  // Doctor version
        staff2.displayInfo();  // Nurse version
    }
}