// src/lms/Student.java
package lms;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private final List<Course> enrolledCourses;

    public Student(String userId, String username, String password) {
        super(userId, username, password);
        this.enrolledCourses = new ArrayList<>();
    }

    @Override
    public String getType() {
        return "Student";
    }

    public List<Course> getEnrolledCourses() {
        return enrolledCourses;
    }

    public void enrollCourse(Course course) {
        if (course != null && !enrolledCourses.contains(course)) {
            enrolledCourses.add(course);
            course.addEnrolledStudent(this); // keep sync
            System.out.println(getUsername() + " successfully enrolled in " + course.getTitle());
        } else if (course != null) {
            System.out.println(getUsername() + " is already enrolled in " + course.getTitle());
        }
    }

    public void unenrollCourse(Course course) {
        if (course != null && enrolledCourses.remove(course)) {
            course.removeEnrolledStudent(this); // keep sync
            System.out.println(getUsername() + " successfully unenrolled from " + course.getTitle());
        } else if (course != null) {
            System.out.println(getUsername() + " was not enrolled in " + course.getTitle());
        }
    }

    @Override
    public String toString() {
        return "Student - " + super.toString() + ", Enrolled Courses: " + enrolledCourses.size();
    }
}
