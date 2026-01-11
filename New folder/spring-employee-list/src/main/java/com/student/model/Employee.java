package com.student.model;

import java.util.List;

public class Employee {

    private int empId;
    private String name;
    private List<String> skills;

    public void setEmpId(int empId) {
        this.empId = empId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public void print() {
        System.out.println("ID: " + empId);
        System.out.println("Name: " + name);
        System.out.println("Skills:");
        for (String s : skills) {
            System.out.println(" - " + s);
        }
        System.out.println("------------------");
    }
}
