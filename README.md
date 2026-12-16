# Assignment 1: Object-Oriented Student Management System

**Author:** [Albina Yelaman], [ST-2607]

## A. Project Overview
This Java console application models a basic academic record and course enrollment system using object-oriented design. It is organized into three classes that divide data storage, course aggregation, and cohort-level reporting:

- **`Student`** represents an individual learner's profile, tracking their name, ID, major, GPA, and earned credits.
- **`Course`** models an academic subject offered by an instructor and manages an internal array of `Student` objects to compute enrollment metrics.
- **`Main`** acts as the entry point that initializes student records, updates their academic progress, assigns them to a course, and evaluates cohort-wide statistics through static helper methods.

Throughout the codebase, core Java concepts—primitive and reference types, conditional validation, loops, object arrays, constructors, encapsulation via private attributes and public accessors/mutators, and object composition—work together to keep program state safe and predictable.

## B. Class Descriptions

### `Student`
- **Private Fields:** `name`, `id`, `major`, `gpa`, `credits`.
- **Constructor:** `Student(String name, String id, String major)` assigns the student's identifying details while setting initial `gpa` to `0.0` and `credits` to `0`.
- **Methods:**
  - Getters and setters for all attributes, enforcing encapsulation and guarding against invalid inputs.
  - `addCredits(int c)` adds credit increments to the current total.
  - `updateGPA(double newGPA)` updates the student's GPA.
  - `isHonors()` checks whether the student qualifies for honors status (`gpa >= 3.5`).
  - `toString()` formats all student attributes into a readable summary string.

### `Course`
- **Private Fields:** `courseName`, `instructor`, `students[]`.
- **Constructor:** `Course(String courseName, String instructor, int arraySize)` initializes course metadata and allocates a `Student` array of the given size.
- **Methods:**
  - `addStudent(Student s, int index)` places a `Student` into the specified slot with index and null checks.
  - `courseAverageGPA()` calculates the average GPA across students in the course.
  - `highestCreditStudent()` finds and returns the student with the highest credit count.
  - `toString()` returns a summary of the course.
- **Composition Relationship:** `Course` owns a private `Student[]` array, keeping student roster management and calculations encapsulated inside `Course`.

## C. Instructions to Compile and Run
Open a terminal inside the `src` directory and run:

```bash
cd src
javac *.java
java Main
```
## D. Screenshots

![Program Output](docs/screenshots/output.png)

The screenshot captures the console output from running `Main`, displaying each student's details, the course summary (average GPA and highest-credit student), and the array analytics results (top-scoring student, honors count, and total credits).

## E. Reflection

Working on this assignment helped me bring together foundational Java topics—variables, conditionals, loops, arrays, classes, and constructors—into a coherent multi-file program. Designing `Student` with private fields and controlled mutator methods showed how encapsulation keeps object state consistent and prevents invalid data from being set directly. Implementing `Course` also made composition concrete: the class holds an array of `Student` objects and uses loops to compute summary values safely.

The main challenges involved handling `null` entries and index boundaries safely, as well as setting up the project cleanly in IntelliJ IDEA and using Git commits to organize the repository on GitHub. Separating responsibilities across `Student`, `Course`, and `Main` made the code easier to read, maintain, and debug.