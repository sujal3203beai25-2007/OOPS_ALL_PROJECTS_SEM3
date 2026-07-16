package DAY10_PROJECT;


import java.util.Scanner;

public class EmailValidation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Read the email as String
        System.out.print("Enter Email: ");
        String email = sc.nextLine();

        // Step 2: Trim leading and trailing spaces
        email = email.trim();

        // Read the required domain
        System.out.print("Enter Required Domain (Example: @chitkara.edu.in): ");
        String domain = sc.nextLine().trim();

        // Step 3: Find the position of @ using indexOf()
        int firstAt = email.indexOf('@');

        // Step 4: Confirm that @ is not the first character
        boolean valid = true;

        if (firstAt <= 0) {
            valid = false;
        }

        // Step 5: Check that no second @ exists using lastIndexOf()
        if (firstAt != email.lastIndexOf('@')) {
            valid = false;
        }

        // Step 6: Use endsWith() for the required domain
        if (!email.endsWith(domain)) {
            valid = false;
        }

        // Display Result
        System.out.println("\nEMAIL VALIDATION");
        System.out.println("Email: " + email);

        if (valid) {
            System.out.println("Status: Valid college email");
        } else {
            System.out.println("Status: Invalid college email");
        }

        sc.close();
    }
}