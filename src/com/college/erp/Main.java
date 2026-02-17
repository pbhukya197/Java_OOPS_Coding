package com.college.erp;

public class Main {

    public static void main(String[] args) {

        // Departments
        Department cse = new Department("CSE", "Dr. Rao");
        Department ece = new Department("ECE", "Dr. Sharma");

        // Faculty
        Faculty f1 = new Faculty(101, "Prof. Kumar", cse);
        Faculty f2 = new Faculty(102, "Prof. Meena", ece);

        // Courses
        Course java = new Course("CS101", "Java Programming", 4);
        Course networks = new Course("EC201", "Computer Networks", 3);

        f1.assignCourse(java);
        f2.assignCourse(networks);

        // Students
        Student s1 = new Student(1, "Praveen", 2022, cse);
        Student s2 = new Student(2, "Anjali", 2021, ece);

        s1.enrollCourse(java, 85);
        s2.enrollCourse(networks, 78);

        // Display info (Polymorphism)
        Person[] people = { s1, s2, f1, f2 };

        for (Person p : people) {
            p.displayInfo();
        }

        // Admin operations
        System.out.println("Changing HOD of CSE...");
        cse.setHod("Dr. Reddy");

        System.out.println("Transferring student Praveen to ECE...");
        s1.changeDepartment(ece);

        s1.displayInfo();
    }
}
