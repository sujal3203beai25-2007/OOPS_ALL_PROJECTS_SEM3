package DAY10_PROJECT;

import java.util.Scanner;

public class StudentNameFormat {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Read first, middle and last name separately
        System.out.print("Enter First Name: ");
        String first = sc.nextLine();

        System.out.print("Enter Middle Name: ");
        String middle = sc.nextLine();

        System.out.print("Enter Last Name: ");
        String last = sc.nextLine();

        // Step 2: Trim each input
        first = first.trim();
        middle = middle.trim();
        last = last.trim();

        // Validation
        if (first.length() == 0 || middle.length() == 0 || last.length() == 0) {
            System.out.println("Invalid input! Name fields cannot be empty.");
            sc.close();
            return;
        }

        // Step 3: Convert the first letter of each part to uppercase
        first = first.substring(0, 1).toUpperCase() +
                first.substring(1).toLowerCase();

        middle = middle.substring(0, 1).toUpperCase() +
                 middle.substring(1).toLowerCase();

        last = last.substring(0, 1).toUpperCase() +
               last.substring(1).toLowerCase();

        // Step 4: Combine the cleaned parts into a full name
        String fullName = first + " " + middle + " " + last;

        // Step 5: Create initials from the first characters
        String initials = first.charAt(0) + ". " +
                          middle.charAt(0) + ". " +
                          last;

        // Step 6: Print formatted outputs
        System.out.println("\nFormatted Name: " + fullName);
        System.out.println("Initial Format: " + initials);

        sc.close();
    }
}