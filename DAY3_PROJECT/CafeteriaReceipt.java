package DAY3_PROJECT;

import java.util.Scanner;

public class CafeteriaReceipt {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Declare variables
        String itemName;
        double unitPrice;
        int quantity;
        double gstRate;
        double subtotal, gstAmount, grandTotal;

        // Read item details
        System.out.print("Enter Item Name: ");
        itemName = sc.nextLine();

        System.out.print("Enter Unit Price: ");
        unitPrice = sc.nextDouble();

        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();

        System.out.print("Enter GST Rate (%): ");
        gstRate = sc.nextDouble();

        // Validation
        if (unitPrice < 0) {
            System.out.println("Error: Unit price cannot be negative.");
            sc.close();
            return;
        }

        if (quantity <= 0) {
            System.out.println("Error: Quantity must be greater than zero.");
            sc.close();
            return;
        }

        if (gstRate < 0 || gstRate > 100) {
            System.out.println("Error: GST rate must be between 0 and 100.");
            sc.close();
            return;
        }

        // Calculations
        subtotal = unitPrice * quantity;
        gstAmount = subtotal * gstRate / 100;
        grandTotal = subtotal + gstAmount;

        // Display receipt
        System.out.println();
        System.out.println("====================================");
        System.out.println("        CAFETERIA RECEIPT");
        System.out.println("====================================");
        System.out.println("Item          : " + itemName);
        System.out.printf("Subtotal      : Rs. %.2f\n", subtotal);
        System.out.printf("GST (%.0f%%)     : Rs. %.2f\n", gstRate, gstAmount);
        System.out.printf("Grand Total   : Rs. %.2f\n", grandTotal);
        System.out.println("====================================");

        sc.close();
    }
}
