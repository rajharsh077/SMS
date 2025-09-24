package ums.models;

public class Student {
    private int id;
    private String name;
    private String course;
    private double grade;
    private String password;

    public Student(int id, String name, String course, double grade, String password) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.grade = grade;
        this.password = password;
    }

    // --- Getters ---
    public int getId() { return id; }
    public String getName() { return name; }
    public String getCourse() { return course; }
    public double getGrade() { return grade; }
    public String getPassword() { return password; }

    // --- Setters (add these if not present) ---
    public void setName(String name) { this.name = name; }
    public void setCourse(String course) { this.course = course; }
    public void setGrade(double grade) { this.grade = grade; }
    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return "Student [ID=" + id + ", Name=" + name +
               ", Course=" + course + ", Grade=" + grade + "]";
    }
}
