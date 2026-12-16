package org.carlos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StudentTest {
    private Student student;
    private Course course;

    @BeforeEach
    void setUp() {
        Department department = new Department("science");
        student = new Student("yi wang", Gender.MALE, null, department);
        course = new Course("programming", 3, department);
        course.addAssignment("Exam", 100);
    }

    @Test
    void registerCourse_updatesBothSides() {
        assertTrue(student.registerCourse(course));
        assertEquals(1, student.getRegisteredCourses().size());
        assertEquals(1, course.getRegisteredStudents().size());
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertEquals(1, course.getFinalScores().size());
    }

    @Test
    void registerCourse_twice() {
        student.registerCourse(course);
        assertFalse(student.registerCourse(course));
        assertEquals(1, course.getRegisteredStudents().size());
    }

    @Test
    void dropCourse_registered() {
        student.registerCourse(course);
        assertTrue(student.dropCourse(course));
        assertTrue(student.getRegisteredCourses().isEmpty());
        assertTrue(course.getRegisteredStudents().isEmpty());
        assertTrue(course.getAssignments().get(0).getScores().isEmpty());
    }

    @Test
    void dropCourse_notRegistered() {
        assertFalse(student.dropCourse(course));
    }

    @Test
    void toSimplifiedString_containsIdNameDepartment() {
        String expected = "Student{studentId=" + student.getStudentId()
                + ", studentName=Yi Wang, departmentName=Science}";
        assertEquals(expected, student.toSimplifiedString());
    }

    @Test
    void toString_containsCourse() {
        student.registerCourse(course);
        assertTrue(student.toString().contains(course.getCourseId()));
    }
}
