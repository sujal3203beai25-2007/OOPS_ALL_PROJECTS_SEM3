//DAY2 => PROJECT 3

package DAY2_PROJECT;

import java.util.Scanner;

public class OrderBill {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        double itemPrice;
        int quantity;
        double deliveryCharge;
        double discountPercentage;
        double subtotal, discountAmount, amountAfterDiscount, finalAmount;

       
        System.out.print("Enter Item Price: ");
        itemPrice = sc.nextDouble();
        System.out.print("Enter Quantity: ");
        quantity = sc.nextInt();
        System.out.print("Enter Delivery Charge: ");
        deliveryCharge = sc.nextDouble();
        System.out.print("Enter Discount Percentage: ");
        discountPercentage = sc.nextDouble();

       
        if (itemPrice < 0 || quantity < 1 || deliveryCharge < 0
                || discountPercentage < 0 || discountPercentage > 100) {

            System.out.println("Invalid input!");
            System.out.println("Item price and delivery charge cannot be negative.");
            System.out.println("Quantity must be at least 1.");
            System.out.println("Discount percentage must be between 0 and 100.");
            return;
        }

       
        subtotal = itemPrice * quantity;
        discountAmount = subtotal * discountPercentage / 100;
        amountAfterDiscount = subtotal - discountAmount;
        finalAmount = amountAfterDiscount + deliveryCharge;

      
        System.out.println();
        System.out.println("====================================");
        System.out.println("           ORDER BILL");
        System.out.println("====================================");
        System.out.printf("Subtotal             : Rs. %.2f\n", subtotal);
        System.out.printf("Discount             : Rs. %.2f\n", discountAmount);
        System.out.printf("Delivery Charge      : Rs. %.2f\n", deliveryCharge);
        System.out.printf("Final Payable Amount : Rs. %.2f\n", finalAmount);
        System.out.println("====================================");

        
    }
}
