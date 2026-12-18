package com.university.service;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;

import com.university.exception.DuplicateRecordException;
import com.university.interfaces.ReportGenerator;
import com.university.interfaces.Searchable;
import com.university.model.Teacher;

public class TeacherService implements Searchable, ReportGenerator {
    private final ArrayList<Teacher> teachers = new ArrayList<>();
    private static final String FILE_NAME = "teachers.txt";

    public boolean addTeacher(Teacher teacher) {
        if (teacher == null) throw new IllegalArgumentException("Teacher cannot be null.");
        if (exists(teacher.getTeacherId())) throw new DuplicateRecordException("Teacher ID already exists!");
        teachers.add(teacher);
        System.out.println("Teacher added successfully!");
        return true;
    }

    public void displayAllTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers registered.");
            return;
        }
        teachers.forEach(Teacher::displayDetails);
    }

    public Teacher searchTeacher(String teacherId) {
        for (Teacher teacher : teachers) {
            if (teacher.getTeacherId().equals(teacherId)) return teacher;
        }
        return null;
    }

    @Override
    public boolean exists(String id) { return searchTeacher(id) != null; }

    public boolean updateTeacher(String teacherId, String newEmail, String newSubject, double newSalary) {
        Teacher teacher = searchTeacher(teacherId);
        if (teacher == null || newSalary < 0 || !Double.isFinite(newSalary)) {
            System.out.println("Teacher not found or invalid salary!");
            return false;
        }
        teacher.setEmail(newEmail);
        teacher.setSubject(newSubject);
        teacher.setSalary(newSalary);
        System.out.println("Teacher updated successfully!");
        return true;
    }

    public boolean deleteTeacher(String teacherId) {
        Teacher teacher = searchTeacher(teacherId);
        if (teacher == null) {
            System.out.println("Teacher not found!");
            return false;
        }
        teachers.remove(teacher);
        System.out.println("Teacher deleted successfully!");
        return true;
    }

    public int getTotalTeachers() { return teachers.size(); }

    public void sortTeachersByName() {
        teachers.sort(Comparator.comparing(Teacher::getName, String.CASE_INSENSITIVE_ORDER));
        displayAllTeachers();
    }

    @Override
    public void generateReport() {
        System.out.println("\\n===== TEACHER REPORT =====");
        System.out.println("Total Teachers: " + getTotalTeachers());
        displayAllTeachers();
    }

    public void saveTeachersToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Teacher t : teachers) {
                writer.write(t.getTeacherId() + "|" + t.getName() + "|" + t.getAge()
                        + "|" + t.getEmail() + "|" + t.getSubject() + "|" + t.getSalary());
                writer.newLine();
            }
            System.out.println("Teacher records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving teacher records: " + e.getMessage());
        }
    }

    public void loadTeachersFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        teachers.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\\\|", -1);
                if (d.length != 6) continue;
                Teacher t = new Teacher(d[1], Integer.parseInt(d[2]), d[3], d[0], d[4],
                        Double.parseDouble(d[5]));
                if (!exists(t.getTeacherId())) teachers.add(t);
            }
            System.out.println("Teacher records loaded successfully!");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading teacher records: " + e.getMessage());
        }
    }
}
