package DAY13_PROJECT;


import java.util.Scanner;

class CartItem {
    String itemName;
    double unitPrice;
    int quantity;

    // Step 1: Parameterized Constructor
    CartItem(String itemName, double unitPrice, int quantity) {
        this.itemName = itemName;
        this.unitPrice = unitPrice;
        this.quantity = quantity;
    }

    // Step 2, 3 & 4: Update quantity and return current object
    CartItem updateQuantity(int quantity) {
        if (quantity > 0) {
            this.quantity = quantity;
        } else {
            System.out.println("Invalid quantity. Quantity not updated.");
        }
        return this;
    }

    // Step 5: Calculate total amount
    double calculateAmount() {
        return unitPrice * quantity;
    }

    // Display item details
    void displayItem() {
        System.out.println("\nCART ITEM");
        System.out.println("Item: " + itemName);
        System.out.printf("Unit Price: Rs. %.2f\n", unitPrice);
        System.out.println("Updated Quantity: " + quantity);
        System.out.printf("Current Total: Rs. %.2f\n", calculateAmount());
    }
}

public class CartItemDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Item Name: ");
        String itemName = sc.nextLine();

        double unitPrice;
        do {
            System.out.print("Enter Unit Price: ");
            unitPrice = sc.nextDouble();

            if (unitPrice < 0) {
                System.out.println("Unit price cannot be negative.");
            }
        } while (unitPrice < 0);

        int quantity;
        do {
            System.out.print("Enter Initial Quantity: ");
            quantity = sc.nextInt();

            if (quantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
            }
        } while (quantity <= 0);

        CartItem item = new CartItem(itemName, unitPrice, quantity);

        int updatedQuantity;
        do {
            System.out.print("Enter Updated Quantity: ");
            updatedQuantity = sc.nextInt();

            if (updatedQuantity <= 0) {
                System.out.println("Quantity must be greater than 0.");
            }
        } while (updatedQuantity <= 0);

        // Step 6: Demonstrate method chaining
        item.updateQuantity(updatedQuantity)
            .displayItem();

        sc.close();
    }
}