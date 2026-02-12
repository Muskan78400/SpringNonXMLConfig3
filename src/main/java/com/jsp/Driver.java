package com.jsp;

import com.jsp.config.Config;


import com.jsp.model.Employee;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {
    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Employee e = context.getBean(Employee.class);

        System.out.println("ID: " + e.getId());
        System.out.println("Name: " + e.getName());
        System.out.println("Department: " + e.getDepartment());
        System.out.println("Monthly Salary: " + e.getSalary());
        System.out.println("Annual Salary: " + e.getAnnualSalary());

        context.close();
    }
}

