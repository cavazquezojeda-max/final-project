package org.carlos;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import org.carlos.util.Util;

import java.util.ArrayList;
import java.util.List;

@EqualsAndHashCode(exclude = {"registeredStudents", "finalScores"})
@Getter
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    private static int nextId = 1;

    private static final double TOTAL_WEIGHT = 100;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if the weights of all assignments add up to 100
     * @return true if the total weight is 100
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;

        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }

        return Math.abs(sum - TOTAL_WEIGHT) < 0.0001;
    }

    /**
     * Adds a student to the course, with null scores
     * @param student the student to add
     * @return false if the student was already in the course
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        finalScores.add(null);

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }

        // keeps both lists in sync
        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        return true;
    }

    /**
     * Calculates the weighted average of every student, a missing score counts as 0
     * @return the averages, in the same order as the registered students
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < averages.length; i++) {
            double sum = 0;

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score != null) {
                    sum += score * assignment.getWeight();
                }
            }

            averages[i] = (int) Math.round(sum / TOTAL_WEIGHT);
        }

        return averages;
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName the name of the assignment
     * @param weight the weight, out of 100
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);

        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }

        assignments.add(assignment);
        return true;
    }

    /**
     * Generates random scores and calculates the final score of every student
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();

        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    public void displayScores() {
        System.out.println(formatScores());
    }

    /**
     * Builds the table of scores, with the assignment averages
     * @return the table as a string
     */
    public String formatScores() {
        String table = String.format("Course: %s(%s)\n%-20s", courseName, courseId, "");

        for (Assignment assignment : assignments) {
            table += String.format("%15s", assignment.getAssignmentName());
        }
        table += String.format("%15s\n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            table += String.format("%-20s", registeredStudents.get(i).getStudentName());

            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);

                if (score == null) {
                    table += String.format("%15s", "-");
                } else {
                    table += String.format("%15d", score);
                }
            }

            Integer finalScore = finalScores.get(i);

            if (finalScore == null) {
                table += String.format("%15s\n", "-");
            } else {
                table += String.format("%15d\n", finalScore);
            }
        }

        table += String.format("%-20s", "Average");

        for (Assignment assignment : assignments) {
            table += String.format("%15d", Math.round(assignment.calcAssignmentAvg()));
        }

        return table;
    }

    public String toSimplifiedString() {
        return String.format("Course{courseId=%s, courseName=%s, credits=%.1f, departmentName=%s}",
                courseId, courseName, credits, department.getDepartmentName());
    }

    @Override
    public String toString() {
        String students = "";

        for (Student student : registeredStudents) {
            students += "\n  " + student.toSimplifiedString();
        }

        return String.format("Course{courseId=%s, courseName=%s, credits=%.1f, departmentName=%s, "
                        + "assignments=%s, registeredStudents=[%s]}\nAssignment weights are %s",
                courseId, courseName, credits, department.getDepartmentName(),
                assignments, students, isAssignmentWeightValid() ? "valid" : "not valid");
    }
}