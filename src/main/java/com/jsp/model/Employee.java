package com.jsp.model;

import org.springframework.stereotype.Component;

@Component
public class Employee {

    private int id = 101;
    private String name = "Muskan";
    private String department = "IT";
    private double salary = 45000;

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    public double getAnnualSalary() {
        return salary * 12;
    }
}
