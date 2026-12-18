package com.university.model;

import java.time.LocalDate;

public class Enrollment {
    private String enrollmentId;
    private Student student;
    private Course course;
    private LocalDate enrollmentDate;
    private String status;

    public Enrollment(String enrollmentId, Student student, Course course) {
        this(enrollmentId, student, course, LocalDate.now(), "Active");
    }

    public Enrollment(String enrollmentId, Student student, Course course,
            LocalDate enrollmentDate, String status) {
        if (enrollmentId == null || enrollmentId.isBlank()) throw new IllegalArgumentException("Enrollment ID cannot be empty.");
        if (student == null || course == null) throw new IllegalArgumentException("Student and course are required.");
        this.enrollmentId = enrollmentId.trim();
        this.student = student;
        this.course = course;
        this.enrollmentDate = enrollmentDate == null ? LocalDate.now() : enrollmentDate;
        setStatus(status);
    }

    public String getEnrollmentId() { return enrollmentId; }
    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public String getStatus() { return status; }

    public void setStatus(String status) {
        if (status == null || status.isBlank()) throw new IllegalArgumentException("Status cannot be empty.");
        this.status = status.trim();
    }

    public void displayEnrollmentDetails() {
        System.out.println("Enrollment ID: " + enrollmentId);
        System.out.println("Student: " + student.getName() + " (" + student.getStudentId() + ")");
        System.out.println("Course: " + course.getCourseName() + " (" + course.getCourseId() + ")");
        System.out.println("Date: " + enrollmentDate);
        System.out.println("Status: " + status);
    }
}
