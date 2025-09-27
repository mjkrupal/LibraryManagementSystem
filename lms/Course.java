// src/lms/Course.java
package lms;

import java.util.ArrayList;
import java.util.List;

public class Course {
    private final String courseId;
    private final String title;
    private final String description;
    private Teacher teacher; // The teacher assigned to this course
    private final List<Student> enrolledStudents; // Students enrolled in this course

    public Course(String courseId, String title, String description, Teacher teacher) {
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.teacher = teacher;
        this.enrolledStudents = new ArrayList<>();
    }

    public String getCourseId() {
        return courseId;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Teacher getTeacher() {
        return teacher;
    }

    public void setTeacher(Teacher teacher) {
        this.teacher = teacher;
    }

    public List<Student> getEnrolledStudents() {
        return enrolledStudents;
    }

    // Method to add a student to this course's enrollment list
    public void addEnrolledStudent(Student student) {
        if (student != null && !enrolledStudents.contains(student)) {
            enrolledStudents.add(student);
        }
    }

    // Method to remove a student from this course's enrollment list
    public void removeEnrolledStudent(Student student) {
        enrolledStudents.remove(student);
    }

    @Override
    public String toString() {
        return "Course ID: " + courseId + ", Title: " + title +
               ", Teacher: " + (teacher != null ? teacher.getUsername() : "Unassigned") +
               ", Enrolled Students: " + enrolledStudents.size();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Course course = (Course) o;
        return courseId.equals(course.courseId);
    }

    @Override
    public int hashCode() {
        return courseId.hashCode();
    }
}
