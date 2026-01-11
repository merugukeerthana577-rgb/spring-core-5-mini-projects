package com.student.model;

public class Student {
    private int id;
    private String name;
    private String course;
    private Address address;

    // Setters
    public void setId(int id) { this.id = id; }
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setAddress(Address address) { this.address = address; }

    public void print() {
        System.out.println(id + " | " + name + " | " + course + " | " + address);
    }
}
