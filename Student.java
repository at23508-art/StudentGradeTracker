
public class Student {
    private String name;
    private double[] grades;
    private int numberOfGrades;

    public Student(String name) {
        this.name = name;
        grades = new double[5];
        numberOfGrades = 0;
    }

    public String getName() {
        return name;
    }

    public int getNumberOfGrades() {
        return numberOfGrades;
    }

    public boolean addGrade(double grade) {
        if (grade < 0 || grade > 100 || numberOfGrades == grades.length) {
            return false;
        }

        grades[numberOfGrades] = grade;
        numberOfGrades++;
        return true;
    }

    public double calculateAverage() {
        if (numberOfGrades == 0) {
            return 0;
        }

        double total = 0;
        for (int i = 0; i < numberOfGrades; i++) {
            total += grades[i];
        }

        return total / numberOfGrades;
    }

    public String getLetterGrade() {
        double average = calculateAverage();

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }

    public boolean hasPassed() {
        return calculateAverage() >= 60;
    }

    public void displayGrades() {
        if (numberOfGrades == 0) {
            System.out.println("No grades have been entered.");
            return;
        }

        System.out.print("Grades: ");
        for (int i = 0; i < numberOfGrades; i++) {
            System.out.printf("%.2f", grades[i]);
            if (i < numberOfGrades - 1) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }
}
