package ums.models;

public class Teacher {
    private int id;
    private String name;
    private String subject;
    private double salary;
    private String password;

    public Teacher(int id, String name, String subject, double salary, String password) {
        this.id = id;
        this.name = name;
        this.subject = subject;
        this.salary = salary;
        this.password = password;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getSubject() {
        return subject;
    }

    public double getSalary() {
        return salary;
    }

    // This is the corrected setter method for salary
    public void setSalary(double salary) {
        this.salary = salary;
    }

    public String getPassword() {
        return password;
    }

    // Optional password setter
    public void setPassword(String password) {
        this.password = password;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Name: " + name + ", Subject: " + subject + ", Salary: " + salary;
    }
}