package org.carlos;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DepartmentTest {
    @Test
    void isDepartmentNameValid_lettersAndSpaces() {
        assertTrue(Department.isDepartmentNameValid("Computer Science"));
    }

    @Test
    void isDepartmentNameValid_digits() {
        assertFalse(Department.isDepartmentNameValid("Math 2"));
    }

    @Test
    void isDepartmentNameValid_blankOrNull() {
        assertFalse(Department.isDepartmentNameValid("  "));
        assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    void constructor_createsIdAndTitleCase() {
        String expectedId = String.format("D%02d", Department.getNextId());
        Department department = new Department("computer science");
        assertEquals(expectedId, department.getDepartmentId());
        assertEquals("Computer Science", department.getDepartmentName());
    }

    @Test
    void constructor_invalidName() {
        Department department = new Department("123");
        assertNull(department.getDepartmentId());
        assertNull(department.getDepartmentName());
    }
}
