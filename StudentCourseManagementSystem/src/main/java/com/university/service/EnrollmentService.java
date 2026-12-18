package com.university.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

import com.university.exception.DuplicateRecordException;
import com.university.interfaces.ReportGenerator;
import com.university.interfaces.Searchable;
import com.university.model.Course;
import com.university.model.Enrollment;
import com.university.model.Student;

public class EnrollmentService implements Searchable, ReportGenerator {
    private final ArrayList<Enrollment> enrollments = new ArrayList<>();
    private static final String FILE_NAME = "enrollments.txt";

    public boolean addEnrollment(Enrollment enrollment) {
        if (enrollment == null) throw new IllegalArgumentException("Enrollment cannot be null.");
        if (exists(enrollment.getEnrollmentId())) throw new DuplicateRecordException("Enrollment ID already exists!");
        enrollments.add(enrollment);
        System.out.println("Enrollment added successfully!");
        return true;
    }

    public void displayAllEnrollments() {
        if (enrollments.isEmpty()) {
            System.out.println("No enrollments available.");
            return;
        }
        enrollments.forEach(Enrollment::displayEnrollmentDetails);
    }

    public Enrollment searchEnrollment(String id) {
        for (Enrollment e : enrollments) {
            if (e.getEnrollmentId().equals(id)) return e;
        }
        return null;
    }

    @Override
    public boolean exists(String id) { return searchEnrollment(id) != null; }

    public boolean updateStatus(String id, String status) {
        Enrollment e = searchEnrollment(id);
        if (e == null) {
            System.out.println("Enrollment not found!");
            return false;
        }
        e.setStatus(status);
        System.out.println("Enrollment status updated.");
        return true;
    }

    public boolean removeEnrollment(String id) {
        Enrollment e = searchEnrollment(id);
        if (e == null) {
            System.out.println("Enrollment not found!");
            return false;
        }
        enrollments.remove(e);
        System.out.println("Enrollment removed.");
        return true;
    }

    public int getTotalEnrollments() { return enrollments.size(); }

    @Override
    public void generateReport() {
        System.out.println("\\n===== ENROLLMENT REPORT =====");
        System.out.println("Total Enrollments: " + getTotalEnrollments());
        displayAllEnrollments();
    }

    public void saveEnrollmentsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Enrollment e : enrollments) {
                writer.write(e.getEnrollmentId() + "|" + e.getStudent().getStudentId() + "|"
                        + e.getCourse().getCourseId() + "|" + e.getEnrollmentDate() + "|" + e.getStatus());
                writer.newLine();
            }
            System.out.println("Enrollment records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving enrollment records: " + e.getMessage());
        }
    }

    public void loadEnrollmentsFromFile(StudentService studentService, CourseService courseService) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        enrollments.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\\\|", -1);
                if (d.length != 5) continue;
                Student student = studentService.searchStudent(d[1]);
                Course course = courseService.searchCourse(d[2]);
                if (student == null || course == null || exists(d[0])) continue;
                enrollments.add(new Enrollment(d[0], student, course, LocalDate.parse(d[3]), d[4]));
            }
            System.out.println("Enrollment records loaded successfully!");
        } catch (IOException | DateTimeParseException | IllegalArgumentException e) {
            System.out.println("Error loading enrollment records: " + e.getMessage());
        }
    }
}
