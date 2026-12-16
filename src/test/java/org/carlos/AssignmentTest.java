package org.carlos;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.junit.jupiter.api.Assertions.*;

class AssignmentTest {
    @Test
    void calcAssignmentAvg_ignoresNull() {
        Assignment assignment = new Assignment("Exam", 50);
        assignment.getScores().addAll(Arrays.asList(80, null, 91));
        assertEquals(85.5, assignment.calcAssignmentAvg(), 0.0001);
    }

    @Test
    void calcAssignmentAvg_noScores() {
        assertEquals(0, new Assignment("Exam", 50).calcAssignmentAvg(), 0.0001);
    }

    @Test
    void toString_containsNameAndWeight() {
        String result = new Assignment("Exam", 50).toString();
        assertTrue(result.contains("assignmentName=Exam"));
        assertTrue(result.contains("weight=50"));
    }
}
