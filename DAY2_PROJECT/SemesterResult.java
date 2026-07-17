// DAY2 => PROJECT 3

package DAY2_PROJECT;

import java.util.Scanner;

public class SemesterResult {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int subject1, subject2, subject3, subject4, subject5;
        int total;
        double percentage;
        boolean pass;

        
        System.out.print("Enter marks of Subject 1 (0-100): ");
        subject1 = sc.nextInt();
        if (subject1 < 0 || subject1 > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            return;
        }

        System.out.print("Enter marks of Subject 2 (0-100): ");
        subject2 = sc.nextInt();
        if (subject2 < 0 || subject2 > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            return;
        }

        System.out.print("Enter marks of Subject 3 (0-100): ");
        subject3 = sc.nextInt();
        if (subject3 < 0 || subject3 > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            return;
        }

        System.out.print("Enter marks of Subject 4 (0-100): ");
        subject4 = sc.nextInt();
        if (subject4 < 0 || subject4 > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            return;
        }

        System.out.print("Enter marks of Subject 5 (0-100): ");
        subject5 = sc.nextInt();
        if (subject5 < 0 || subject5 > 100) {
            System.out.println("Invalid marks! Marks should be between 0 and 100.");
            return;
        }

        
        total = subject1 + subject2 + subject3 + subject4 + subject5;
        percentage = (total / 500.0) * 100;
        pass = percentage >= 40;

        
        
        System.out.println("=================================");
        System.out.println("       SEMESTER RESULT");
        System.out.println("=================================");
        System.out.println("Total Marks : " + total + " / 500");
        System.out.printf("Percentage  : %.2f%%\n" , percentage);

        if (pass) {
            System.out.println("Result      : PASS");
        } else {
            System.out.println("Result      : FAIL");
        }

        System.out.println("=================================");

        
    }
}