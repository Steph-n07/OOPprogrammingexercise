import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Welcome message
        System.out.println("================================");
        System.out.println("     STUDENT GRADE CALCULATOR");
        System.out.println("================================");

        // Get student information
        System.out.print("Enter student name: ");
        String name = input.nextLine();

        System.out.print("Enter your course: ");
        String course = input.nextLine();

        // Get marks
        System.out.print("Enter assignment mark (out of 100): ");
        double assignment = input.nextDouble();

        System.out.print("Enter exam mark (out of 100): ");
        double exam = input.nextDouble();

        // Calculate average
        double average = (assignment + exam) / 2;

        // Determine grade
        char grade;

        if (average >= 80) {
            grade = 'A';
        } else if (average >= 70) {
            grade = 'B';
        } else if (average >= 60) {
            grade = 'C';
        } else if (average >= 50) {
            grade = 'D';
        } else {
            grade = 'F';
        }

        // Display results
        System.out.println("\n================================");
        System.out.println("         STUDENT REPORT");
        System.out.println("================================");

        System.out.println("Student Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Assignment Mark: " + assignment);
        System.out.println("Exam Mark: " + exam);
        System.out.printf("Average: %.2f%%%n", average);
        System.out.println("Final Grade: " + grade);

        if (grade == 'F') {
            System.out.println("Status: Failed. Keep practising!");
        } else {
            System.out.println("Status: Passed. Well done!");
        }

        System.out.println("================================");

        input.close();
    }
}
