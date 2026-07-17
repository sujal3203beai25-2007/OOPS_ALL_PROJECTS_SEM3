//DAY4 => PROJECT 1

package DAY4_PROJECT;


import java.util.Scanner;

public class AcademicDecision {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        double percentage;
        double attendance;
        String grade;
        boolean scholarship;

       
        System.out.print("Enter Percentage: ");
        percentage = sc.nextDouble();

        System.out.print("Enter Attendance: ");
        attendance = sc.nextDouble();

        
        if (percentage < 0 || percentage > 100 ||
            attendance < 0 || attendance > 100) {

            System.out.println("Validation: Invalid input.");
            System.out.println("Percentage and Attendance must be between 0 and 100.");
           return;
        }

       
        if (percentage >= 85) {
            grade = "A";
        } else if (percentage >= 75) {
            grade = "B";
        } else if (percentage >= 60) {
            grade = "C";
        } else if (percentage >= 40) {
            grade = "D";
        } else {
            grade = "F";
        }

        
        scholarship = (percentage >= 85 && attendance >= 90);

       
        
        System.out.println("=================================");
        System.out.println("      ACADEMIC DECISION");
        System.out.println("=================================");
        System.out.println("Grade         : " + grade);

        if (scholarship) {
            System.out.println("Scholarship   : Eligible");
        } else {
            System.out.println("Scholarship   : Not Eligible");
        }

        System.out.println("Validation    : Input accepted");
        System.out.println("=================================");

   
    }
}