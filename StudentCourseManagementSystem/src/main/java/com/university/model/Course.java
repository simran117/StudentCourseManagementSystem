package com.university.model;

public class Course {
    private String courseId;
    private String courseName;
    private int credits;
    private Teacher teacher;

    public Course(String courseId, String courseName, int credits, Teacher teacher) {
        setCourseId(courseId);
        setCourseName(courseName);
        setCredits(credits);
        this.teacher = teacher;
    }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) {
        if (courseId == null || courseId.isBlank()) throw new IllegalArgumentException("Course ID cannot be empty.");
        this.courseId = courseId.trim();
    }

    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) {
        if (courseName == null || courseName.isBlank()) throw new IllegalArgumentException("Course name cannot be empty.");
        this.courseName = courseName.trim();
    }

    public int getCredits() { return credits; }
    public void setCredits(int credits) {
        if (credits <= 0) throw new IllegalArgumentException("Credits must be positive.");
        this.credits = credits;
    }

    public Teacher getTeacher() { return teacher; }
    public void setTeacher(Teacher teacher) { this.teacher = teacher; }

    public void displayCourseDetails() {
        System.out.println("Course ID: " + courseId);
        System.out.println("Course Name: " + courseName);
        System.out.println("Credits: " + credits);
        System.out.println("Teacher: " + (teacher == null ? "Not Assigned" : teacher.getName()));
    }
}
