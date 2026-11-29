# Student Grade Tracker: Honors Project Reflection

*Draft for personal revision before submission*

## Concepts Strengthened

While working on the Student Grade Tracker, I practiced combining several Programming Principles I concepts into one program instead of using each concept in a separate exercise. One of the most important concepts was methods. I separated the program into methods for displaying the menu, adding students, adding grades, and viewing student information. This made the code easier to organize and helped me understand how a method can complete one specific task.

I also practiced using arrays and ArrayLists. Each Student object uses an array to store up to five grades. The GradeBook class uses an ArrayList because the program needs to be able to store a changing number of students. Working with both structures helped me understand that arrays have a fixed size, while an ArrayList can grow as items are added.

Another important concept was object-oriented programming. The Student class represents an individual student, while the GradeBook class manages the collection of students. Their fields are private, and public methods allow the rest of the program to work with their information. This helped me see how classes can divide a larger problem into smaller responsibilities.

## Challenges and How I Addressed Them

One challenge was deciding how to organize the program across multiple classes. It would have been possible to put everything inside the main method, but that would make the program harder to read and maintain. I addressed this by giving each class a clear responsibility and using methods to connect the parts.

Input validation was another challenge. Users might enter letters when the program expects a number, enter a grade outside the 0-to-100 range, or try to add a duplicate student. I used conditional statements to check the input and try/catch blocks to handle invalid numeric input without allowing the program to stop unexpectedly.

Calculating averages also required careful handling. A student might not have any grades yet, so the program checks the number of grades before dividing. This prevents division by zero.

## Connection to Future Programming Courses

This project connects to future programming courses because larger programs require more than writing statements that run in order. They require planning, organizing information, designing methods, and creating classes that work together. These skills will be useful when learning more advanced object-oriented programming, data structures, software development, and other computer science topics.

The project also gave me practice reading errors, testing different situations, and improving code. Those habits will matter in future programming courses because programs become more complex as new concepts are introduced.

## What I Would Improve

If I had more time, I would add the ability to save student information to a text file so that the data remains available after the program closes. I would also consider allowing more than five grades per student, adding a way to edit or remove a grade, and creating a graphical user interface. These improvements would make the program more useful while giving me opportunities to practice file input/output and additional Java concepts.

## Conclusion

Overall, the Student Grade Tracker gave me a way to apply the main concepts from Programming Principles I in one project. It helped me practice breaking a problem into classes and methods, organizing information with arrays and an ArrayList, using loops and decisions, and handling invalid input. It also showed me how the concepts from the course can work together to solve a practical problem.
