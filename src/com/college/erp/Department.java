package com.college.erp;

public class Department {

    private String name;
    private String hod;

    public Department(String name, String hod) {
        this.name = name;
        this.hod = hod;
    }

    public String getName() {
        return name;
    }

    public String getHod() {
        return hod;
    }

    public void setHod(String hod) {
        this.hod = hod;
    }
}
