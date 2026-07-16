package DAY3_PROJECT;

import java.util.Scanner;

public class TrainingFeedback {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // ================= INPUT SECTION =================

        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Content Rating (1-5): ");
        int contentRating = sc.nextInt();

        System.out.print("Enter Explanation Rating (1-5): ");
        int explanationRating = sc.nextInt();

        System.out.print("Enter Practical Work Rating (1-5): ");
        int practicalRating = sc.nextInt();

        // Validation
        if (contentRating < 1 || contentRating > 5 ||
            explanationRating < 1 || explanationRating > 5 ||
            practicalRating < 1 || practicalRating > 5) {

            System.out.println("Error: Ratings must be between 1 and 5.");
            sc.close();
            return;
        }

        // ================= PROCESSING SECTION =================

        int totalRating = contentRating + explanationRating + practicalRating;
        double averageRating = totalRating / 3.0;

        // ================= OUTPUT SECTION =================

        System.out.println();
        System.out.println("====================================");
        System.out.println("       TRAINING FEEDBACK");
        System.out.println("====================================");
        System.out.println("Student Name   : " + studentName);
        System.out.println("Content        : " + contentRating + "/5");
        System.out.println("Explanation    : " + explanationRating + "/5");
        System.out.println("Practical Work : " + practicalRating + "/5");
        System.out.printf("Average Rating : %.2f/5%n", averageRating);
        System.out.println("====================================");

        sc.close();
    }
}