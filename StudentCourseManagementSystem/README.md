# Student & Course Management System

## 1. Project Overview

The **Student & Course Management System** is a Java-based console application developed using Object-Oriented Programming (OOP) principles. The system is designed to simplify and manage essential university operations, including student records, teacher information, courses, and student enrollments.

The application provides a menu-driven interface that allows users to add, view, search, update, and delete records. It also supports report generation and file-based data storage to maintain records between application sessions.

## 2. Project Objectives

- Develop a practical Java application using OOP concepts.
- Manage student and teacher information efficiently.
- Create and maintain university course records.
- Manage student enrollment in courses.
- Implement data storage using file handling.
- Apply exception handling and input validation.
- Generate reports for different management modules.

## 3. Technologies Used

- **Java 21:** Core programming language.
- **Eclipse IDE:** Development environment.
- **Apache Maven:** Project and dependency management.
- **Java Collections:** Managing records using ArrayList and HashMap.
- **File Handling:** Saving and loading application data.
- **Git and GitHub:** Version control and project hosting.

## 4. Key Features

### Student Management
- Add new student records.
- Display all students.
- Search students by ID.
- Update student information.
- Delete student records.

### Teacher Management
- Add teacher details.
- View all teachers.
- Search teachers.
- Update teacher information.
- Delete teacher records.

### Course Management
- Create new courses.
- Display available courses.
- Search and update courses.
- Delete courses.
- Assign teachers to courses.

### Enrollment Management
- Enroll students in courses.
- View enrollment records.
- Prevent duplicate enrollments.
- Manage student-course relationships.

### Report Generation
- Generate student reports.
- Generate teacher reports.
- Generate course reports.
- Generate enrollment reports.

### Data Persistence
- Save records into text files.
- Load previously saved records when the application starts.
- Maintain data between application sessions.

## 5. Object-Oriented Programming Concepts

This project demonstrates the following OOP concepts:

**1. Encapsulation**

Classes use private fields and public methods to control access to their data.

**2. Inheritance**

The `Student` and `Teacher` classes inherit common properties and methods from the abstract `Person` class.

**3. Polymorphism**

Common parent-class references and overridden methods allow different object types to be handled through a shared interface.

**4. Abstraction**

The abstract `Person` class provides a common structure for people in the system while hiding implementation details.

**5. Interfaces**

The `Searchable` and `ReportGenerator` interfaces define common behaviours for searching records and generating reports.

## 6. Project Structure

```text
StudentCourseManagementSystem/
│
├── pom.xml
├── README.md
│
├── src/
│   └── main/
│       └── java/
│           └── com/
│               └── university/
│                   │
│                   ├── Main.java
│                   │
│                   ├── model/
│                   │   ├── Person.java
│                   │   ├── Student.java
│                   │   ├── Teacher.java
│                   │   ├── Course.java
│                   │   └── Enrollment.java
│                   │
│                   ├── service/
│                   │   ├── StudentService.java
│                   │   ├── TeacherService.java
│                   │   ├── CourseService.java
│                   │   └── EnrollmentService.java
│                   │
│                   ├── interfaces/
│                   │   ├── Searchable.java
│                   │   └── ReportGenerator.java
│                   │
│                   ├── exception/
│                   │   └── DuplicateRecordException.java
│                   │
│                   └── util/
│                       └── InputHelper.java
│
└── Data files/
    ├── students.txt
    ├── teachers.txt
    ├── courses.txt
    └── enrollments.txt
```

*Note: The data files are created or populated by the application when records are saved. Their actual location depends on the application's working directory.*

## 7. Installation and Execution

### Prerequisites

Make sure the following software is installed:

- Java Development Kit (JDK 21)
- Eclipse IDE
- Apache Maven

### Steps to Run the Project

1. Download or clone the project repository.
2. Open Eclipse IDE.
3. Select **File → Import → Existing Maven Projects**.
4. Browse to the project folder.
5. Select the `pom.xml` file and click Finish.
6. Right-click the project.
7. Select **Maven → Update Project**.
8. Navigate to `src/main/java/com/university/Main.java`.
9. Right-click `Main.java`.
10. Select **Run As → Java Application**.

The main menu will appear in the Eclipse Console.

## 8. Testing

The application was tested using different scenarios, including:

- Adding and displaying student records.
- Searching, updating, and deleting records.
- Adding and managing teacher information.
- Creating and managing courses.
- Assigning teachers to courses.
- Enrolling students in courses.
- Handling duplicate records and invalid inputs.
- Generating management reports.
- Verifying saved data after restarting the application.

## 9. Exception Handling and Validation

The application uses exception handling to manage invalid inputs and unexpected situations.

A custom `DuplicateRecordException` is implemented to handle duplicate record entries. Input validation helps ensure that users enter appropriate information while interacting with the system.

## 10. Future Enhancements

The project can be extended with additional features, such as:

- JavaFX graphical user interface.
- Database integration using MySQL.
- Student attendance management.
- Fee management system.
- Examination and grade management.
- User authentication and role-based access.
- Exporting reports to PDF or Excel.

## 11. Conclusion

The Student & Course Management System demonstrates how Java and Object-Oriented Programming concepts can be applied to develop a practical university management application.

Through this project, concepts such as inheritance, encapsulation, abstraction, polymorphism, interfaces, collections, exception handling, and file handling are applied in a structured application.

The project provides a foundation for developing more advanced university management systems in the future.

---

**Project Name:** Student & Course Management System  
**Language:** Java  
**Build Tool:** Maven  
**IDE:** Eclipse  
**Java Version:** 21