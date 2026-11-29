# Student Grade Tracker

## Description
Student Grade Tracker is a beginner-friendly Java console program for organizing student names and grades. A user can add students, enter up to five grades for each student, calculate averages, view letter grades and pass/fail status, and find the student with the highest average.

## Features
- Add a student to the grade book.
- Prevent blank names and duplicate student names.
- Add up to five grades per student.
- Validate grades so they are between 0 and 100.
- Display all students and their averages.
- View one student's grades and results.
- Find the highest student average.
- Count the students in the grade book.
- Handle invalid menu choices and invalid number input.

## How to Run
You need a Java Development Kit (JDK) installed.

1. Download or clone this repository.
2. Open a terminal in the project folder.
3. Compile the Java files:

   ```bash
   javac -d out src/*.java
   ```

4. Run the program:

   ```bash
   java -cp out Main
   ```

If you use Eclipse, create a Java project and add the three files from the `src` folder. Run `Main.java`.

## Program Structure
- `Main.java` displays the menu, gets user input, and calls the grade-book methods.
- `GradeBook.java` stores and manages Student objects using an ArrayList.
- `Student.java` stores one student's name and grades and calculates the student's results.

## Programming Principles I Concepts
- **Variables and data types:** `String`, `int`, `double`, and `boolean`.
- **Expressions and math:** grade totals, averages, and comparisons.
- **Selection:** `if`, `else if`, `else`, and `switch`.
- **Loops:** `do-while`, `while`, and `for`.
- **Methods:** methods with parameters and return values.
- **Strings:** name trimming and case-insensitive name comparisons.
- **Arrays:** each Student object stores grades in a `double[]`.
- **ArrayList:** GradeBook stores a changeable list of Student objects.
- **Classes and objects:** `Student` and `GradeBook` are custom classes.
- **Encapsulation:** fields are private and accessed through public methods.
- **Exception handling:** `try`/`catch` handles invalid numeric input.

## Testing Checklist
1. Add a student with a name.
2. Try adding the same name again; it should be rejected.
3. Add grades such as 90, 80, and 70; the average should be 80.00.
4. Try entering a grade below 0 or above 100; it should be rejected.
5. Try entering letters instead of a menu number; the program should ask again.
6. View all students and one student's details.
7. Check the highest average.
8. Try adding more than five grades to one student.
9. Exit using option 0.

## Reflection
See `Reflection.md` for the project reflection draft.
