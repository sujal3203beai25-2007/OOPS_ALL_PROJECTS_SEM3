package DAY8_PROJECT;

import java.util.Scanner;

public class SalesPerformance {

    static Scanner sc = new Scanner(System.in);

    // Method to read monthly sales
    public static void readSales(double[] sales) {

        for (int i = 0; i < sales.length; i++) {

            while (true) {
                System.out.print("Enter sales for Month " + (i + 1) + ": Rs. ");
                sales[i] = sc.nextDouble();

                // Validation
                if (sales[i] >= 0) {
                    break;
                } else {
                    System.out.println("Invalid input! Sales cannot be negative.");
                }
            }
        }
    }

    // Method to calculate annual sales
    public static double calculateTotal(double[] sales) {

        double total = 0;

        for (int i = 0; i < sales.length; i++) {
            total = total + sales[i];
        }

        return total;
    }

    // Method to calculate average monthly sales
    public static double calculateAverage(double[] sales) {

        double total = calculateTotal(sales);
        return total / sales.length;
    }

    // Method to count target-achieving months
    public static int countTargetMonths(double[] sales, double target) {

        int count = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= target) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

        // Create array of size 12
        double[] sales = new double[12];

        // Read monthly sales
        readSales(sales);

        // Read target
        System.out.print("Enter Monthly Sales Target: Rs. ");
        double target = sc.nextDouble();

        if (target < 0) {
            System.out.println("Error: Target cannot be negative.");
            sc.close();
            return;
        }

        // Call methods
        double annualSales = calculateTotal(sales);
        double averageSales = calculateAverage(sales);
        int targetMonths = countTargetMonths(sales, target);

        // Display result
        System.out.println();
        System.out.println("====================================");
        System.out.println("      SALES PERFORMANCE");
        System.out.println("====================================");

        System.out.println("Monthly Sales:");
        for (int i = 0; i < sales.length; i++) {
            System.out.printf("Month %2d : Rs. %.2f%n", (i + 1), sales[i]);
        }

        System.out.println("------------------------------------");
        System.out.printf("Annual Sales            : Rs. %.2f%n", annualSales);
        System.out.printf("Average Monthly Sales   : Rs. %.2f%n", averageSales);
        System.out.println("Months Achieving Target : " + targetMonths);
        System.out.println("====================================");

        sc.close();
    }
}