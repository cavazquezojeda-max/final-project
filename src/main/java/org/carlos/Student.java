package org.carlos;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.carlos.util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(exclude = "registeredCourses")
@Getter
@Setter
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    private static int nextId = 1;

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Registers the student in a course
     * @param course the course to register
     * @return false if the course was already registered
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        // adds this student to the course, with null scores
        course.registerStudent(this);
        return true;
    }

    /**
     * Drops a course and removes the student's scores from it
     * @param course the course to drop
     * @return false if the course was not registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }

        int idx = course.getRegisteredStudents().indexOf(this);
        course.getRegisteredStudents().remove(idx);
        course.getFinalScores().remove(idx);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().remove(idx);
        }

        registeredCourses.remove(course);
        return true;
    }

    /**
     * Converts the student to a short string
     * @return the id, name and department name
     */
    public String toSimplifiedString() {
        return String.format("Student{studentId=%s, studentName=%s, departmentName=%s}",
                studentId, studentName, department.getDepartmentName());
    }

    @Override
    public String toString() {
        String courses = "";

        for (Course course : registeredCourses) {
            courses += String.format("\n  Course{courseId=%s, courseName=%s, departmentName=%s}",
                    course.getCourseId(), course.getCourseName(),
                    course.getDepartment().getDepartmentName());
        }

        return String.format("Student{studentId=%s, studentName=%s, gender=%s, address=%s, "
                        + "department=%s, registeredCourses=[%s]}",
                studentId, studentName, gender, address, department, courses);
    }
}
