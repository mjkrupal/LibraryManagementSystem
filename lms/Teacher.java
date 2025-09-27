// src/lms/Teacher.java
package lms;

import java.util.ArrayList;
import java.util.List;

public class Teacher extends User {
    private final List<Course> teachingCourses;

    public Teacher(String userId, String username, String password) {
        super(userId, username, password);
        this.teachingCourses = new ArrayList<>();
    }

    @Override
    public String getType() {
        return "Teacher";
    }

    public List<Course> getTeachingCourses() {
        return teachingCourses;
    }

    public void assignCourse(Course course) {
        if (course != null && !teachingCourses.contains(course)) {
            teachingCourses.add(course);
            if (course.getTeacher() != this) {
                course.setTeacher(this); // keep sync
            }
            System.out.println(getUsername() + " is now assigned to teach " + course.getTitle());
        } else if (course != null) {
            System.out.println(getUsername() + " is already assigned to " + course.getTitle());
        }
    }

    @Override
    public String toString() {
        return "Teacher - " + super.toString() + ", Teaching Courses: " + teachingCourses.size();
    }
}
