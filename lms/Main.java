// src/lms/Main.java
package lms;

import java.util.*;

public class Main {
    private static final List<Student> students = new ArrayList<>();
    private static final List<Teacher> teachers = new ArrayList<>();
    private static final List<Course> courses = new ArrayList<>();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        // Sample Data
        Teacher t1 = new Teacher("T01", "alice", "1234");
        Teacher t2 = new Teacher("T02", "bob", "1234");
        teachers.add(t1);
        teachers.add(t2);

        Student s1 = new Student("S01", "charlie", "1234");
        Student s2 = new Student("S02", "diana", "1234");
        students.add(s1);
        students.add(s2);

        Course c1 = new Course("C01", "Java Programming", "Intro to Java", t1);
        Course c2 = new Course("C02", "Database Systems", "Intro to DBMS", t2);
        courses.add(c1);
        courses.add(c2);

        // Assign courses to teachers
        t1.assignCourse(c1);
        t2.assignCourse(c2);

        // Menu loop
        while (true) {
            System.out.println("\n===== LMS MENU =====");
            System.out.println("1. Show all courses");
            System.out.println("2. Show all students");
            System.out.println("3. Show all teachers");
            System.out.println("4. Enroll student to course");
            System.out.println("5. Unenroll student from course");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> showCourses();
                case 2 -> showStudents();
                case 3 -> showTeachers();
                case 4 -> enrollStudent();
                case 5 -> unenrollStudent();
                case 6 -> {
                    System.out.println("Exiting... Goodbye!");
                    return;
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }

    // Show all courses
    private static void showCourses() {
        if (courses.isEmpty()) {
            System.out.println("No courses available.");
        } else {
            courses.forEach(System.out::println);
        }
    }

    // Show all students
    private static void showStudents() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            students.forEach(System.out::println);
        }
    }

    // Show all teachers
    private static void showTeachers() {
        if (teachers.isEmpty()) {
            System.out.println("No teachers available.");
        } else {
            teachers.forEach(System.out::println);
        }
    }

    // Enroll student
    private static void enrollStudent() {
        System.out.print("Enter student ID: ");
        String sid = sc.nextLine();
        Student student = findStudentById(sid);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter course ID: ");
        String cid = sc.nextLine();
        Course course = findCourseById(cid);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        student.enrollCourse(course);
    }

    // Unenroll student
    private static void unenrollStudent() {
        System.out.print("Enter student ID: ");
        String sid = sc.nextLine();
        Student student = findStudentById(sid);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.print("Enter course ID: ");
        String cid = sc.nextLine();
        Course course = findCourseById(cid);

        if (course == null) {
            System.out.println("Course not found.");
            return;
        }

        student.unenrollCourse(course);
    }

    // Helpers
    private static Student findStudentById(String id) {
        return students.stream().filter(s -> s.getUserId().equals(id)).findFirst().orElse(null);
    }


    private static Course findCourseById(String id) {
        return courses.stream().filter(c -> c.getCourseId().equals(id)).findFirst().orElse(null);
    }
}
