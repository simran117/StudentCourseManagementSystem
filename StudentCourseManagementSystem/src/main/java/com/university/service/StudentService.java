package com.university.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

import com.university.exception.DuplicateRecordException;
import com.university.interfaces.ReportGenerator;
import com.university.interfaces.Searchable;
import com.university.model.Student;

public class StudentService implements Searchable, ReportGenerator {
    private final ArrayList<Student> students = new ArrayList<>();
    private final Map<String, Student> studentIndex = new HashMap<>();
    private static final String FILE_NAME = "students.txt";

    public boolean addStudent(Student student) {
        if (student == null) throw new IllegalArgumentException("Student cannot be null.");
        if (exists(student.getStudentId())) throw new DuplicateRecordException("Student ID already exists!");
        students.add(student);
        studentIndex.put(student.getStudentId(), student);
        System.out.println("Student added successfully!");
        return true;
    }

    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }
        students.forEach(Student::displayDetails);
    }

    public Student searchStudent(String studentId) {
        return studentIndex.get(studentId);
    }

    @Override
    public boolean exists(String id) {
        return studentIndex.containsKey(id);
    }

    public boolean updateStudent(String studentId, String newEmail, int newSemester) {
        Student student = searchStudent(studentId);
        if (student == null || newSemester <= 0) {
            System.out.println("Student not found or invalid semester!");
            return false;
        }
        student.setEmail(newEmail);
        student.setSemester(newSemester);
        System.out.println("Student updated successfully!");
        return true;
    }

    public boolean deleteStudent(String studentId) {
        Student student = searchStudent(studentId);
        if (student == null) {
            System.out.println("Student not found!");
            return false;
        }
        students.remove(student);
        studentIndex.remove(studentId);
        System.out.println("Student deleted successfully!");
        return true;
    }

    public int getTotalStudents() { return students.size(); }

    public void sortStudentsByName() {
        students.sort(Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
        displayAllStudents();
    }

    @Override
    public void generateReport() {
        System.out.println("\\n===== STUDENT REPORT =====");
        System.out.println("Total Students: " + getTotalStudents());
        displayAllStudents();
    }

    public void saveStudentsToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Student s : students) {
                writer.write(s.getStudentId() + "|" + s.getName() + "|" + s.getAge()
                        + "|" + s.getEmail() + "|" + s.getSemester());
                writer.newLine();
            }
            System.out.println("Student records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving student records: " + e.getMessage());
        }
    }

    public void loadStudentsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        students.clear();
        studentIndex.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\\\|", -1);
                if (d.length != 5) continue;
                Student s = new Student(d[1], Integer.parseInt(d[2]), d[3], d[0], Integer.parseInt(d[4]));
                if (!exists(s.getStudentId())) {
                    students.add(s);
                    studentIndex.put(s.getStudentId(), s);
                }
            }
            System.out.println("Student records loaded successfully!");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading student records: " + e.getMessage());
        }
    }
}
