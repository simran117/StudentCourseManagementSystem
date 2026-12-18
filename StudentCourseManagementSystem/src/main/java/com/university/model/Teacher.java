package com.university.model;

public class Teacher extends Person {
    private String teacherId;
    private String subject;
    private double salary;

    public Teacher(String name, int age, String email, String teacherId, String subject, double salary) {
        super(name, age, email);
        setTeacherId(teacherId);
        setSubject(subject);
        setSalary(salary);
    }

    public String getTeacherId() { return teacherId; }
    public void setTeacherId(String teacherId) {
        if (teacherId == null || teacherId.isBlank()) throw new IllegalArgumentException("Teacher ID cannot be empty.");
        this.teacherId = teacherId.trim();
    }

    public String getSubject() { return subject; }
    public void setSubject(String subject) {
        if (subject == null || subject.isBlank()) throw new IllegalArgumentException("Subject cannot be empty.");
        this.subject = subject.trim();
    }

    public double getSalary() { return salary; }
    public void setSalary(double salary) {
        if (!Double.isFinite(salary) || salary < 0) throw new IllegalArgumentException("Salary cannot be negative.");
        this.salary = salary;
    }

    @Override
    public void displayDetails() {
        System.out.println("Teacher ID: " + teacherId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Email: " + getEmail());
        System.out.println("Subject: " + subject);
        System.out.println("Salary: " + salary);
    }
}
