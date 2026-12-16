# Introduction to Programming - Final Project (420-SF1-RE)

- **Student name:** Carlos Vazquez-Ojeda
- **Student number:** 2679448

## Description

A small school management system written in Java. It models addresses,
departments, students, courses and assignments:

- Students can register for and drop courses.
- Courses hold weighted assignments (total weight 100).
- Random scores can be generated, then shown in a table with the
  assignment averages and each student's weighted average.
- Names are stored in title case and postal codes are validated (`A1B2C3`).

## Class diagram

![Class diagram](docs/class-diagram.png)

## How to run

Open the project in IntelliJ (Maven, JDK 21), run `org.carlos.Main`,
and run the tests under `src/test/java`.
