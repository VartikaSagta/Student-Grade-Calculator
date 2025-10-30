import java.util.Scanner;

public class StudentGradeCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of subjects: ");
        int n = sc.nextInt();

        String[] subjects = new String[n];
        int[] credits = new int[n];
        int[] marks = new int[n];
        int[] gradePoints = new int[n];
        String[] grades = new String[n];

        for (int i = 0; i < n; i++) {
            sc.nextLine(); // consume newline
            System.out.print("\nEnter subject name: ");
            subjects[i] = sc.nextLine();

            System.out.print("Enter subject credit: ");
            credits[i] = sc.nextInt();

            System.out.print("Enter marks (out of 100): ");
            marks[i] = sc.nextInt();

            // Calculate grade and grade point
            if (marks[i] >= 91) {
                grades[i] = "A+";
                gradePoints[i] = 10;
            } else if (marks[i] >= 81) {
                grades[i] = "A";
                gradePoints[i] = 9;
            } else if (marks[i] >= 71) {
                grades[i] = "B";
                gradePoints[i] = 8;
            } else if (marks[i] >= 61) {
                grades[i] = "C";
                gradePoints[i] = 7;
            } else if (marks[i] >= 51) {
                grades[i] = "D";
                gradePoints[i] = 6;
            } else if (marks[i] >= 41) {
                grades[i] = "E";
                gradePoints[i] = 5;
            } else {
                grades[i] = "F";
                gradePoints[i] = 0;
            }
        }

        // Calculate SGPA
        int totalCredits = 0;
        double weightedSum = 0;
        for (int i = 0; i < n; i++) {
            weightedSum += gradePoints[i] * credits[i];
            totalCredits += credits[i];
        }

        double sgpa = weightedSum / totalCredits;

        // Display results
        System.out.println("\n--- Result Summary ---");
        System.out.printf("%-15s %-10s %-10s %-10s\n", "Subject", "Marks", "Grade", "Credit");
        for (int i = 0; i < n; i++) {
            System.out.printf("%-15s %-10d %-10s %-10d\n", subjects[i], marks[i], grades[i], credits[i]);
        }
        System.out.printf("\nSGPA: %.2f\n", sgpa);
        sc.close();
    }
}
