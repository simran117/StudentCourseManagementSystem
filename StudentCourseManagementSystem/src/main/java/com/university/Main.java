package com.university;

import java.util.Scanner;

import com.university.model.Course;
import com.university.model.Enrollment;
import com.university.model.Student;
import com.university.model.Teacher;
import com.university.service.CourseService;
import com.university.service.EnrollmentService;
import com.university.service.StudentService;
import com.university.service.TeacherService;
import com.university.util.InputHelper;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StudentService studentService = new StudentService();
        TeacherService teacherService = new TeacherService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        // Load related records in dependency order.
        studentService.loadStudentsFromFile();
        teacherService.loadTeachersFromFile();
        courseService.loadCoursesFromFile(teacherService);
        enrollmentService.loadEnrollmentsFromFile(studentService, courseService);

        boolean running = true;
        while (running) {
            System.out.println("\\n========== UNIVERSITY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Student Management");
            System.out.println("2. Teacher Management");
            System.out.println("3. Course Management");
            System.out.println("4. Enrollment Management");
            System.out.println("5. Reports");
            System.out.println("6. Exit");

            int choice = InputHelper.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1 -> studentMenu(scanner, studentService);
                case 2 -> teacherMenu(scanner, teacherService);
                case 3 -> courseMenu(scanner, courseService, teacherService);
                case 4 -> enrollmentMenu(scanner, enrollmentService, studentService, courseService);
                case 5 -> reportMenu(scanner, studentService, teacherService, courseService, enrollmentService);
                case 6 -> {
                    saveAll(studentService, teacherService, courseService, enrollmentService);
                    running = false;
                    System.out.println("Thank you for using the system.");
                }
                default -> System.out.println("Invalid choice. Please select 1-6.");
            }
        }
        scanner.close();
    }

    private static void studentMenu(Scanner scanner, StudentService service) {
        boolean back = false;
        while (!back) {
            System.out.println("\\n===== STUDENT MANAGEMENT =====");
            System.out.println("1. Add student\\n2. Display students\\n3. Search student");
            System.out.println("4. Update student\\n5. Delete student\\n6. Sort students by name\\n7. Back");
            int choice = InputHelper.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1 -> {
                    String id = InputHelper.readText(scanner, "Student ID: ");
                    String name = InputHelper.readText(scanner, "Name: ");
                    int age = InputHelper.readPositiveInt(scanner, "Age: ");
                    String email = InputHelper.readText(scanner, "Email: ");
                    int semester = InputHelper.readPositiveInt(scanner, "Semester: ");
                    service.addStudent(new Student(name, age, email, id, semester));
                }
                case 2 -> service.displayAllStudents();
                case 3 -> {
                    Student student = service.searchStudent(InputHelper.readText(scanner, "Student ID: "));
                    if (student == null) System.out.println("Student not found.");
                    else student.displayDetails();
                }
                case 4 -> {
                    String id = InputHelper.readText(scanner, "Student ID to update: ");
                    String email = InputHelper.readText(scanner, "New email: ");
                    int semester = InputHelper.readPositiveInt(scanner, "New semester: ");
                    service.updateStudent(id, email, semester);
                }
                case 5 -> service.deleteStudent(InputHelper.readText(scanner, "Student ID to delete: "));
                case 6 -> service.sortStudentsByName();
                case 7 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void teacherMenu(Scanner scanner, TeacherService service) {
        boolean back = false;
        while (!back) {
            System.out.println("\\n===== TEACHER MANAGEMENT =====");
            System.out.println("1. Add teacher\\n2. Display teachers\\n3. Search teacher");
            System.out.println("4. Update teacher\\n5. Delete teacher\\n6. Back");
            int choice = InputHelper.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1 -> {
                    String id = InputHelper.readText(scanner, "Teacher ID: ");
                    String name = InputHelper.readText(scanner, "Name: ");
                    int age = InputHelper.readPositiveInt(scanner, "Age: ");
                    String email = InputHelper.readText(scanner, "Email: ");
                    String subject = InputHelper.readText(scanner, "Subject: ");
                    double salary = InputHelper.readNonNegativeDouble(scanner, "Salary: ");
                    service.addTeacher(new Teacher(name, age, email, id, subject, salary));
                }
                case 2 -> service.displayAllTeachers();
                case 3 -> {
                    Teacher teacher = service.searchTeacher(InputHelper.readText(scanner, "Teacher ID: "));
                    if (teacher == null) System.out.println("Teacher not found.");
                    else teacher.displayDetails();
                }
                case 4 -> {
                    String id = InputHelper.readText(scanner, "Teacher ID to update: ");
                    String email = InputHelper.readText(scanner, "New email: ");
                    String subject = InputHelper.readText(scanner, "New subject: ");
                    double salary = InputHelper.readNonNegativeDouble(scanner, "New salary: ");
                    service.updateTeacher(id, email, subject, salary);
                }
                case 5 -> service.deleteTeacher(InputHelper.readText(scanner, "Teacher ID to delete: "));
                case 6 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void courseMenu(Scanner scanner, CourseService service, TeacherService teacherService) {
        boolean back = false;
        while (!back) {
            System.out.println("\\n===== COURSE MANAGEMENT =====");
            System.out.println("1. Add course\\n2. Display courses\\n3. Search course");
            System.out.println("4. Update course\\n5. Assign teacher\\n6. Delete course\\n7. Back");
            int choice = InputHelper.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1 -> {
                    String id = InputHelper.readText(scanner, "Course ID: ");
                    String name = InputHelper.readText(scanner, "Course name: ");
                    int credits = InputHelper.readPositiveInt(scanner, "Credits: ");
                    service.addCourse(new Course(id, name, credits, null));
                }
                case 2 -> service.displayAllCourses();
                case 3 -> {
                    Course course = service.searchCourse(InputHelper.readText(scanner, "Course ID: "));
                    if (course == null) System.out.println("Course not found.");
                    else course.displayCourseDetails();
                }
                case 4 -> {
                    String id = InputHelper.readText(scanner, "Course ID to update: ");
                    String name = InputHelper.readText(scanner, "New course name: ");
                    int credits = InputHelper.readPositiveInt(scanner, "New credits: ");
                    service.updateCourse(id, name, credits);
                }
                case 5 -> {
                    String courseId = InputHelper.readText(scanner, "Course ID: ");
                    String teacherId = InputHelper.readText(scanner, "Teacher ID to assign: ");
                    Teacher teacher = teacherService.searchTeacher(teacherId);
                    if (teacher == null) System.out.println("Teacher not found.");
                    else service.assignTeacher(courseId, teacher);
                }
                case 6 -> service.deleteCourse(InputHelper.readText(scanner, "Course ID to delete: "));
                case 7 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void enrollmentMenu(Scanner scanner, EnrollmentService service,
            StudentService studentService, CourseService courseService) {
        boolean back = false;
        while (!back) {
            System.out.println("\\n===== ENROLLMENT MANAGEMENT =====");
            System.out.println("1. Enroll student\\n2. Display enrollments\\n3. Search enrollment");
            System.out.println("4. Change enrollment status\\n5. Remove enrollment\\n6. Back");
            int choice = InputHelper.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1 -> {
                    String enrollmentId = InputHelper.readText(scanner, "Enrollment ID: ");
                    Student student = studentService.searchStudent(InputHelper.readText(scanner, "Student ID: "));
                    Course course = courseService.searchCourse(InputHelper.readText(scanner, "Course ID: "));
                    if (student == null || course == null) {
                        System.out.println("Student or course not found. Enrollment cancelled.");
                    } else {
                        service.addEnrollment(new Enrollment(enrollmentId, student, course));
                    }
                }
                case 2 -> service.displayAllEnrollments();
                case 3 -> {
                    Enrollment enrollment = service.searchEnrollment(
                            InputHelper.readText(scanner, "Enrollment ID: "));
                    if (enrollment == null) System.out.println("Enrollment not found.");
                    else enrollment.displayEnrollmentDetails();
                }
                case 4 -> {
                    String id = InputHelper.readText(scanner, "Enrollment ID: ");
                    String status = InputHelper.readText(scanner, "New status (Active/Completed/Cancelled): ");
                    service.updateStatus(id, status);
                }
                case 5 -> service.removeEnrollment(InputHelper.readText(scanner, "Enrollment ID to remove: "));
                case 6 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void reportMenu(Scanner scanner, StudentService students, TeacherService teachers,
            CourseService courses, EnrollmentService enrollments) {
        boolean back = false;
        while (!back) {
            System.out.println("\\n===== REPORTS =====");
            System.out.println("1. Student report\\n2. Teacher report\\n3. Course report");
            System.out.println("4. Enrollment report\\n5. All reports\\n6. Back");
            int choice = InputHelper.readInt(scanner, "Enter choice: ");
            switch (choice) {
                case 1 -> students.generateReport();
                case 2 -> teachers.generateReport();
                case 3 -> courses.generateReport();
                case 4 -> enrollments.generateReport();
                case 5 -> {
                    students.generateReport();
                    teachers.generateReport();
                    courses.generateReport();
                    enrollments.generateReport();
                }
                case 6 -> back = true;
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void saveAll(StudentService students, TeacherService teachers,
            CourseService courses, EnrollmentService enrollments) {
        // Save dependent records before the records they reference.
        enrollments.saveEnrollmentsToFile();
        courses.saveCoursesToFile();
        teachers.saveTeachersToFile();
        students.saveStudentsToFile();
    }
}
