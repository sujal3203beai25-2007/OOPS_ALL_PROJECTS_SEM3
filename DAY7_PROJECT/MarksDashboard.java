//DAY7 => PROJECT 2

package DAY7_PROJECT;

import java.util.Scanner;

public class MarksDashboard {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        int[] marks = new int[5];

        int total = 0;
        int passedSubjects = 0;
        int failedSubjects = 0;
        double average;

       
        for (int i = 0; i < 5; i++) {

            while (true) {
                System.out.print("Enter marks for Subject " + (i + 1) + " (0-100): ");
                marks[i] = sc.nextInt();

                if (marks[i] >= 0 && marks[i] <= 100) {
                    break;
                } else {
                    System.out.println("Invalid marks! Please enter marks between 0 and 100.");
                }
            }
        }

    
        for (int i = 0; i < 5; i++) {

            total = total + marks[i];

            if (marks[i] >= 40) {
                passedSubjects++;
            } else {
                failedSubjects++;
            }
        }

       
        average = total / 5.0;

     
      
        System.out.println("=================================");
        System.out.println("       MARKS DASHBOARD");
        System.out.println("=================================");

        System.out.print("Marks: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(marks[i] + " ");
        }

   
        System.out.println("---------------------------------");
        System.out.println("Total            : " + total);
        System.out.printf("Average          : %.2f%n", average);
        System.out.println("Passed Subjects  : " + passedSubjects);
        System.out.println("Failed Subjects  : " + failedSubjects);
        System.out.println("=================================");

       
    }
}