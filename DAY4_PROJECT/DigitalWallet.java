package DAY4_PROJECT;

import java.util.Scanner;

public class DigitalWallet {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Initialize wallet balance
        double balance = 1000.00;
        double amount;
        int choice;

        do {

            // Display menu
            System.out.println("\n==============================");
            System.out.println("      DIGITAL WALLET");
            System.out.println("==============================");
            System.out.println("Initial Balance : Rs. " + String.format("%.2f", balance));
            System.out.println("1. Add Money");
            System.out.println("2. Make Payment");
            System.out.println("3. View Balance");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter amount to add: Rs. ");
                    amount = sc.nextDouble();

                    if (amount > 0) {
                        balance = balance + amount;
                        System.out.println("Money added successfully.");
                        System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    } else {
                        System.out.println("Invalid amount.");
                    }
                    break;

                case 2:
                    System.out.print("Enter payment amount: Rs. ");
                    amount = sc.nextDouble();

                    if (amount <= 0) {
                        System.out.println("Invalid amount.");
                    } else if (amount > balance) {
                        System.out.println("Insufficient balance.");
                    } else {
                        balance = balance - amount;
                        System.out.println("Payment completed.");
                        System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    }
                    break;

                case 3:
                    System.out.printf("Current Balance: Rs. %.2f%n", balance);
                    break;

                case 4:
                    System.out.println("Thank you.");
                    break;

                default:
                    System.out.println("Invalid choice. Please select between 1 and 4.");
            }

        } while (choice != 4);

        sc.close();
    }
}