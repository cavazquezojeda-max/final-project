package org.carlos;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CourseTest {
    private Department department;
    private Course course;
    private Student student;

    @BeforeEach
    void setUp() {
        department = new Department("science");
        course = new Course("programming", 3, department);
        student = new Student("yi wang", Gender.MALE, null, department);
    }

    @Test
    void constructor_idAndName() {
        assertTrue(course.getCourseId().startsWith("C-" + department.getDepartmentId() + "-"));
        assertEquals("Programming", course.getCourseName());
    }

    @Test
    void isAssignmentWeightValid_total100() {
        course.addAssignment("A1", 40);
        course.addAssignment("A2", 60);
        assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    void isAssignmentWeightValid_total90() {
        course.addAssignment("A1", 90);
        assertFalse(course.isAssignmentWeightValid());
    }

    @Test
    void addAssignment_afterRegistrationAddsNullScore() {
        course.registerStudent(student);
        assertTrue(course.addAssignment("A1", 100));
        assertEquals(1, course.getAssignments().get(0).getScores().size());
        assertNull(course.getAssignments().get(0).getScores().get(0));
    }

    @Test
    void registerStudent_twice() {
        assertTrue(course.registerStudent(student));
        assertFalse(course.registerStudent(student));
        assertEquals(1, student.getRegisteredCourses().size());
    }

    @Test
    void calcStudentsAverage_weighted() {
        course.addAssignment("A1", 40);
        course.addAssignment("A2", 60);
        course.registerStudent(student);
        course.getAssignments().get(0).getScores().set(0, 50);
        course.getAssignments().get(1).getScores().set(0, 100);
        assertArrayEquals(new int[]{80}, course.calcStudentsAverage());
    }

    @Test
    void formatScores_containsStudentAndAverage() {
        course.addAssignment("A1", 100);
        course.registerStudent(student);
        assertTrue(course.formatScores().contains("Yi Wang"));
        assertTrue(course.formatScores().contains("Average"));
    }

    @Test
    void toSimplifiedString_hasDepartmentName() {
        assertTrue(course.toSimplifiedString().contains("departmentName=Science"));
    }

    @Test
    void toString_showsWeightValidity() {
        assertTrue(course.toString().contains("not valid"));
    }
}
