package com.student.model;

import java.util.Map;

public class Student {

    private int id;
    private String name;
    private Map<String, Integer> marks;

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMarks(Map<String, Integer> marks) {
        this.marks = marks;
    }

    public void print() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Marks:");
        for (Map.Entry<String, Integer> e : marks.entrySet()) {
            System.out.println(" " + e.getKey() + " = " + e.getValue());
        }
        System.out.println("------------------");
    }
}
