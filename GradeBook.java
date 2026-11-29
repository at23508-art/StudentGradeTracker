import java.util.ArrayList;


public class GradeBook {
    private ArrayList<Student> students;

    public GradeBook() {
        students = new ArrayList<Student>();
    }

    public boolean addStudent(String name) {
        if (name == null || name.trim().isEmpty() || findStudent(name) != null) {
            return false;
        }

        students.add(new Student(name.trim()));
        return true;
    }

    public Student findStudent(String name) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getName().equalsIgnoreCase(name.trim())) {
                return students.get(i);
            }
        }
        return null;
    }

    public boolean addGrade(String studentName, double grade) {
        Student student = findStudent(studentName);
        if (student == null) {
            return false;
        }
        return student.addGrade(grade);
    }

    public void displayAllStudents() {
        if (students.size() == 0) {
            System.out.println("There are no students in the grade book yet.");
            return;
        }

        System.out.println("\n--- Student Grade Report ---");
        for (int i = 0; i < students.size(); i++) {
            Student student = students.get(i);
            System.out.printf("%s | Average: %.2f | Letter grade: %s | %s%n",
                    student.getName(),
                    student.calculateAverage(),
                    student.getLetterGrade(),
                    student.hasPassed() ? "Passed" : "Not passed");
        }
    }

    public void displayStudentDetails(String name) {
        Student student = findStudent(name);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\nStudent: " + student.getName());
        student.displayGrades();

        if (student.getNumberOfGrades() == 0) {
            System.out.println("Average: Not available");
        } else {
            System.out.printf("Average: %.2f%n", student.calculateAverage());
            System.out.println("Letter grade: " + student.getLetterGrade());
            System.out.println(student.hasPassed() ? "Status: Passed" : "Status: Not passed");
        }
    }

    public void displayTopStudent() {
        if (students.size() == 0) {
            System.out.println("There are no students in the grade book yet.");
            return;
        }

        Student topStudent = null;

        for (int i = 0; i < students.size(); i++) {
            Student current = students.get(i);
            if (current.getNumberOfGrades() > 0 &&
                    (topStudent == null ||
                    current.calculateAverage() > topStudent.calculateAverage())) {
                topStudent = current;
            }
        }

        if (topStudent == null) {
            System.out.println("No grades have been entered yet.");
        } else {
            System.out.printf("Highest average: %s with %.2f%n",
                    topStudent.getName(), topStudent.calculateAverage());
        }
    }

    public int getStudentCount() {
        return students.size();
    }
}
