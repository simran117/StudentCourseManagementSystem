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
import com.university.model.Course;
import com.university.model.Teacher;

public class CourseService implements Searchable, ReportGenerator {
    private final ArrayList<Course> courses = new ArrayList<>();
    private static final String FILE_NAME = "courses.txt";

    public boolean addCourse(Course course) {
        if (course == null) throw new IllegalArgumentException("Course cannot be null.");
        if (exists(course.getCourseId())) throw new DuplicateRecordException("Course ID already exists!");
        courses.add(course);
        System.out.println("Course added successfully!");
        return true;
    }

    public void displayAllCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }
        courses.forEach(Course::displayCourseDetails);
    }

    public Course searchCourse(String courseId) {
        for (Course course : courses) {
            if (course.getCourseId().equals(courseId)) return course;
        }
        return null;
    }

    @Override
    public boolean exists(String id) { return searchCourse(id) != null; }

    public boolean updateCourse(String courseId, String newCourseName, int newCredits) {
        Course course = searchCourse(courseId);
        if (course == null || newCredits <= 0) {
            System.out.println("Course not found or invalid credits!");
            return false;
        }
        course.setCourseName(newCourseName);
        course.setCredits(newCredits);
        System.out.println("Course updated successfully!");
        return true;
    }

    public boolean assignTeacher(String courseId, Teacher teacher) {
        Course course = searchCourse(courseId);
        if (course == null || teacher == null) {
            System.out.println("Course or teacher not found!");
            return false;
        }
        course.setTeacher(teacher);
        System.out.println("Teacher assigned successfully!");
        return true;
    }

    public boolean deleteCourse(String courseId) {
        Course course = searchCourse(courseId);
        if (course == null) {
            System.out.println("Course not found!");
            return false;
        }
        courses.remove(course);
        System.out.println("Course deleted successfully!");
        return true;
    }

    public int getTotalCourses() { return courses.size(); }

    public void sortCoursesByName() {
        courses.sort(Comparator.comparing(Course::getCourseName, String.CASE_INSENSITIVE_ORDER));
        displayAllCourses();
    }

    @Override
    public void generateReport() {
        System.out.println("\\n===== COURSE REPORT =====");
        System.out.println("Total Courses: " + getTotalCourses());
        displayAllCourses();
    }

    public void saveCoursesToFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME))) {
            for (Course c : courses) {
                String teacherId = c.getTeacher() == null ? "NONE" : c.getTeacher().getTeacherId();
                writer.write(c.getCourseId() + "|" + c.getCourseName() + "|" + c.getCredits() + "|" + teacherId);
                writer.newLine();
            }
            System.out.println("Course records saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving course records: " + e.getMessage());
        }
    }

    public void loadCoursesFromFile(TeacherService teacherService) {
        File file = new File(FILE_NAME);
        if (!file.exists()) return;
        courses.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] d = line.split("\\\\|", -1);
                if (d.length != 4) continue;
                Teacher teacher = "NONE".equals(d[3]) ? null : teacherService.searchTeacher(d[3]);
                Course c = new Course(d[0], d[1], Integer.parseInt(d[2]), teacher);
                if (!exists(c.getCourseId())) courses.add(c);
            }
            System.out.println("Course records loaded successfully!");
        } catch (IOException | IllegalArgumentException e) {
            System.out.println("Error loading course records: " + e.getMessage());
        }
    }
}
