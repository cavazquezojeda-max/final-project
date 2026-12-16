package org.carlos;

public class Main {
    public static void main(String[] args) {
        Department department = new Department("computer science");
        Address address = new Address(821, "Sainte Croix", "Montreal", Province.QC, "h4l3x9");

        Course course = new Course("programming", 3, department);
        course.addAssignment("Assignment01", 30);
        course.addAssignment("Assignment02", 30);
        course.addAssignment("Exam01", 40);

        Student james = new Student("james zimbardo", Gender.MALE, address, department);
        Student artemovka = new Student("artemovka popescu", Gender.FEMALE, address, department);
        artemovka.registerCourse(course);
        james.registerCourse(course);

        course.generateScores();
        course.displayScores();

        System.out.println();
        System.out.println(course);
        System.out.println(artemovka);
    }
}
