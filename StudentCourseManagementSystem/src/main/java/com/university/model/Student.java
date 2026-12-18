package com.university.model;

public class Student extends Person {
    private String studentId;
    private int semester;

    public Student(String name, int age, String email, String studentId, int semester) {
        super(name, age, email);
        setStudentId(studentId);
        setSemester(semester);
    }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) {
        if (studentId == null || studentId.isBlank()) throw new IllegalArgumentException("Student ID cannot be empty.");
        this.studentId = studentId.trim();
    }

    public int getSemester() { return semester; }
    public void setSemester(int semester) {
        if (semester <= 0) throw new IllegalArgumentException("Semester must be positive.");
        this.semester = semester;
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + studentId);
        System.out.println("Name: " + getName());
        System.out.println("Age: " + getAge());
        System.out.println("Email: " + getEmail());
        System.out.println("Semester: " + semester);
    }
}
