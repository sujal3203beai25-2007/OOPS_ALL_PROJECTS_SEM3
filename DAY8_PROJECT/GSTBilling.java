package DAY8_PROJECT;

import java.util.Scanner;

public class GSTBilling {

    // Method to create a new array with GST-added prices
    public static double[] addTax(double[] prices, double taxRate) {

        // Create a new array of the same length
        double[] newPrices = new double[prices.length];

        // Calculate GST-adjusted prices
        for (int i = 0; i < prices.length; i++) {
            newPrices[i] = prices[i] + (prices[i] * taxRate / 100);
        }

        return newPrices;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Read number of items
        System.out.print("Enter Number of Items: ");
        int n = sc.nextInt();

        // Validation
        if (n <= 0) {
            System.out.println("Error: Number of items must be greater than 0.");
            sc.close();
            return;
        }

        // Create original prices array
        double[] prices = new double[n];

        // Read original prices
        for (int i = 0; i < n; i++) {

            while (true) {
                System.out.print("Enter Price of Item " + (i + 1) + ": ");
                prices[i] = sc.nextDouble();

                if (prices[i] >= 0) {
                    break;
                } else {
                    System.out.println("Invalid price! Price cannot be negative.");
                }
            }
        }

        // Read GST percentage
        System.out.print("Enter GST Percentage: ");
        double gst = sc.nextDouble();

        if (gst < 0) {
            System.out.println("Error: GST percentage cannot be negative.");
            sc.close();
            return;
        }

        // Call method
        double[] gstPrices = addTax(prices, gst);

        // Display results
        System.out.println();
        System.out.println("==============================================");
        System.out.println("              BILLING SYSTEM");
        System.out.println("==============================================");

        System.out.print("ORIGINAL PRICES      : ");
        for (int i = 0; i < prices.length; i++) {
            System.out.printf("%.2f ", prices[i]);
        }

        System.out.println();

        System.out.print("GST-ADJUSTED PRICES  : ");
        for (int i = 0; i < gstPrices.length; i++) {
            System.out.printf("%.2f ", gstPrices[i]);
        }

        System.out.println();
        System.out.println("==============================================");

        sc.close();
    }
}