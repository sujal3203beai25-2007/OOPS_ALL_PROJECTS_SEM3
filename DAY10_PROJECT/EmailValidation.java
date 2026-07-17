//DAY10 => PROJECT 1

package DAY10_PROJECT;


import java.util.Scanner;

public class EmailValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

      
        email = email.trim();

      
        System.out.print("Enter Required Domain (Example: @chitkara.edu.in): ");
        String domain = sc.nextLine().trim();

       
        int firstAt = email.indexOf('@');

        
        boolean valid = true;

        if (firstAt <= 0) {
            valid = false;
        }

   
        if (firstAt != email.lastIndexOf('@')) {
            valid = false;
        }

        if (!email.endsWith(domain)) {
            valid = false;
        }


        System.out.println("\nEMAIL VALIDATION");
        System.out.println("Email: " + email);

        if (valid) {
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("Status: Invalid college email");
        }

    }
}