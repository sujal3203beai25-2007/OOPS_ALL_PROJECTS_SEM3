package DAY13_PROJECT;


import java.util.Scanner;

class Product {
    String productId;
    String name;
    double price;
    int quantity;

    // Parameterized Constructor using this keyword
    Product(String productId, String name, double price, int quantity) {
        this.productId = productId;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    // Method to calculate total value
    double calculateTotalValue() {
        return price * quantity;
    }

    // Method to display product details
    void displayProduct() {
        System.out.println("\nPRODUCT BILL");
        System.out.println("Product: " + productId + " - " + name);
        System.out.printf("Price: Rs. %.2f\n", price);
        System.out.println("Quantity: " + quantity);
        System.out.printf("Total Value: Rs. %.2f\n", calculateTotalValue());
    }
}

public class ProductDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product[] products = new Product[2];

        for (int i = 0; i < products.length; i++) {

            System.out.println("\nEnter Details of Product " + (i + 1));

            System.out.print("Product ID: ");
            String productId = sc.nextLine();

            System.out.print("Product Name: ");
            String name = sc.nextLine();

            double price;
            do {
                System.out.print("Price: ");
                price = sc.nextDouble();

                if (price < 0) {
                    System.out.println("Price cannot be negative.");
                }
            } while (price < 0);

            int quantity;
            do {
                System.out.print("Quantity: ");
                quantity = sc.nextInt();

                if (quantity < 0) {
                    System.out.println("Quantity cannot be negative.");
                }
            } while (quantity < 0);

            sc.nextLine(); // Consume newline

            products[i] = new Product(productId, name, price, quantity);
        }

        System.out.println("\nPRODUCT DETAILS");

        for (int i = 0; i < products.length; i++) {
            products[i].displayProduct();
        }

        sc.close();
    }
}