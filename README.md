# Marks Management System

A small console program written in Java. It helps to keep student marks, see reports, and find the top student. It is built to show the basic ideas of 
Object-Oriented Programming (OOP).

## What it can do

- Add a new student
- Add or update a mark for a subject
- See one student's report (marks, average, grade)
- See all students
- Find the top student (highest average)
- Remove a student

## Project files

| File                 | What it does                                                                    |
|------                |-------------------------------------------------------------------------------- |
| `Mark.java`          | Holds one subject and its score. Checks that the score is between 0 and 100.    |
| `Student.java`       | Holds a student's ID, name and list of marks. Calculates the average and grade. |
| `MarksManager.java`  | Keeps the list of all students. Adds, finds, removes and shows them.            |
| `Main.java`          | Shows the menu and reads what the user types.                                   |

## OOP ideas used

- **Class and Object:** `Student`, `Mark` and `MarksManager` are classes. Each student is an object.
- **Encapsulation:** Fields are `private`. They are used only through getters and setters. For example, `Mark` will not accept a score below 0 or above 100.
- **Abstraction:** `Main` does not know how marks are stored. It only calls methods like `addStudent()` and `findStudent()`.
- **Composition:** A `Student` has many `Mark` objects. `MarksManager` has many `Student` objects.

## Grade table

| Average      | Grade |
|---------     |-------|
| 75 and above | A     |
| 65 to 74     | B     |
| 50 to 64     | C     |
| 40 to 49     | S     |
| Below 40     | F     |

Can change these in the `getGrade()` method in `Student.java`.

## Example run

```
Marks Management System
1. Add student
2. Add / update mark
3. View student report
...
Choose: 1
ID: S1
Name: Amal
Student added.
```
