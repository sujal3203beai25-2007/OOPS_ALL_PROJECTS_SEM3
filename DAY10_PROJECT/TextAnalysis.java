package DAY10_PROJECT;

import java.util.Scanner;

public class TextAnalysis {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Read the complete sentence
        System.out.print("Enter Feedback: ");
        String feedback = sc.nextLine();

        // Step 2: Convert to lowercase
        feedback = feedback.toLowerCase();

        int vowels = 0;
        int consonants = 0;
        int digits = 0;
        int spaces = 0;
        int otherSymbols = 0;

        // Step 3: Traverse the string using charAt()
        for (int i = 0; i < feedback.length(); i++) {
            char ch = feedback.charAt(i);

            // Step 4: Classify each character
            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            } else if (Character.isDigit(ch)) {
                digits++;
            } else if (Character.isSpaceChar(ch)) {
                spaces++;
            } else {
                otherSymbols++;
            }
        }

        // Step 5 & 6: Display all counts
        System.out.println("\nTEXT ANALYSIS");
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Spaces: " + spaces);
        System.out.println("Other Symbols: " + otherSymbols);

        sc.close();
    }
}