import java.util.Scanner;


public class Main {
    private static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        GradeBook gradeBook = new GradeBook();
        int choice;

        System.out.println("       STUDENT GRADE TRACKER");

        do {
            displayMenu();
            choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addStudent(gradeBook);
                    break;
                case 2:
                    addGrade(gradeBook);
                    break;
                case 3:
                    gradeBook.displayAllStudents();
                    break;
                case 4:
                    viewStudent(gradeBook);
                    break;
                case 5:
                    gradeBook.displayTopStudent();
                    break;
                case 6:
                    System.out.println("There are " + gradeBook.getStudentCount()
                            + " student(s) in the grade book.");
                    break;
                case 0:
                    System.out.println("Thank you for using Student Grade Tracker!");
                    break;
                default:
                    System.out.println("Invalid choice. Please choose a number from 0 to 6.");
            }
        } while (choice != 0);

        input.close();
    }

    public static void displayMenu() {
        System.out.println("\n--------------- MENU ---------------");
        System.out.println("1. Add a student");
        System.out.println("2. Add a grade");
        System.out.println("3. Display all students");
        System.out.println("4. View one student's details");
        System.out.println("5. Find the highest average");
        System.out.println("6. Count students");
        System.out.println("0. Exit");
    }

    public static void addStudent(GradeBook gradeBook) {
        System.out.print("Enter the student's name: ");
        String name = input.nextLine().trim();

        if (gradeBook.addStudent(name)) {
            System.out.println("Student added successfully.");
        } else {
            System.out.println("Student was not added. Enter a name that is not already listed.");
        }
    }

    public static void addGrade(GradeBook gradeBook) {
        System.out.print("Enter the student's name: ");
        String name = input.nextLine().trim();

        Student student = gradeBook.findStudent(name);
        if (student == null) {
            System.out.println("Student not found. Add the student first.");
            return;
        }

        if (student.getNumberOfGrades() == 5) {
            System.out.println("This student already has the maximum of five grades.");
            return;
        }

        double grade = readDouble("Enter a grade from 0 to 100: ");

        if (gradeBook.addGrade(name, grade)) {
            System.out.println("Grade added successfully.");
        } else {
            System.out.println("Grade must be between 0 and 100.");
        }
    }

    public static void viewStudent(GradeBook gradeBook) {
        System.out.print("Enter the student's name: ");
        String name = input.nextLine().trim();
        gradeBook.displayStudentDetails(name);
    }

    public static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine();

            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = input.nextLine();

            try {
                double number = Double.parseDouble(value.trim());
                if (number >= 0 && number <= 100) {
                    return number;
                }
                System.out.println("The grade must be between 0 and 100.");
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
