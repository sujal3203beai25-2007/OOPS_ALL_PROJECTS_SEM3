package DAY3_PROJECT;

import java.util.Scanner;

public class AdmissionProfile {

    public static void main(String[] args) {

       
        Scanner sc = new Scanner(System.in);

     
        String name;
        int rollNumber;
        String programme;
        int semester;
        String email;
        String city;

        
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter Roll Number: ");
        rollNumber = sc.nextInt();

        System.out.print("Enter Semester (1-8): ");
        semester = sc.nextInt();

  
        sc.nextLine();

        System.out.print("Enter Programme: ");
        programme = sc.nextLine();

        System.out.print("Enter Email: ");
        email = sc.nextLine();

        System.out.print("Enter City: ");
        city = sc.nextLine();

  
        if (rollNumber <= 0) {
            System.out.println("Error: Roll number must be positive.");
            sc.close();
            return;
        }

        if (semester < 1 || semester > 8) {
            System.out.println("Error: Semester must be between 1 and 8.");
            sc.close();
            return;
        }

   
        System.out.println();
        System.out.println("========================================");
        System.out.println("         ADMISSION PROFILE");
        System.out.println("========================================");
        System.out.println("Name        : " + name);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Programme   : " + programme);
        System.out.println("Semester    : " + semester);
        System.out.println("Email       : " + email);
        System.out.println("City        : " + city);
        System.out.println("========================================");

        
    }
}
