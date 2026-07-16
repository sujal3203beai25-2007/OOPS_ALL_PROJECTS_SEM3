package DAY9_PROJECT;

import java.util.Scanner;

public class StudentAssessment {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create a 5 x 3 integer array
        int[][] marks = new int[5][3];

        // Read marks using nested loops
        System.out.println("Enter marks for 5 students (3 assessments each):");

        for (int i = 0; i < 5; i++) {
            System.out.println("Student " + (i + 1) + ":");

            for (int j = 0; j < 3; j++) {

                while (true) {
                    System.out.print("Assessment " + (j + 1) + ": ");
                    marks[i][j] = sc.nextInt();

                    // Validation
                    if (marks[i][j] >= 0 && marks[i][j] <= 100) {
                        break;
                    } else {
                        System.out.println("Invalid marks! Enter marks between 0 and 100.");
                    }
                }
            }
        }

        // Display student-wise result
        System.out.println();
        System.out.println("==========================================");
        System.out.println("      STUDENT RESULT SUMMARY");
        System.out.println("==========================================");

        for (int i = 0; i < 5; i++) {

            int total = 0;

            // Calculate total
            for (int j = 0; j < 3; j++) {
                total = total + marks[i][j];
            }

            // Calculate average
            double average = total / 3.0;

            System.out.printf("Student %d: Total %d, Average %.2f%n",
                    (i + 1), total, average);
        }

        System.out.println("==========================================");

        sc.close();
    }
}