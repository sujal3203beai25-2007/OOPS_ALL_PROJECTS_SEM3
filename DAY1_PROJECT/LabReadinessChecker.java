//PROJECT 1

import java.util.Scanner;

public class LabReadinessChecker {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter Student Name: ");
        String studentName = sc.nextLine();

        System.out.print("Enter Laboratory Name: ");
        String labName = sc.nextLine();

        
        if (studentName.trim().length() == 0) {
            System.out.println("Error: Student name cannot be empty.");
            return;
        }

        if (labName.trim().length() == 0) {
            System.out.println("Error: Laboratory name cannot be empty.");
            return;
        }

       
        
        System.out.println("========================================");
        System.out.println("       JAVA LAB READINESS CHECK");
        System.out.println("========================================");
        System.out.println("Student Name : " + studentName);
        System.out.println("Laboratory   : " + labName);
        System.out.println("Status       : Java environment is ready.");
        System.out.println();
        System.out.println("Compile Command : javac LabReadinessChecker.java");
        System.out.println("Run Command     : java LabReadinessChecker");
        System.out.println("========================================");

       
    }
}