//DAY7 => PROJECT 2

package DAY8_PROJECT;

import java.util.Scanner;

public class GSTBilling {

  
    public static double[] addTax(double[] prices, double taxRate) {

       
        double[] newPrices = new double[prices.length];

       
        for (int i = 0; i < prices.length; i++) {
            newPrices[i] = prices[i] + (prices[i] * taxRate / 100);
        }

        return newPrices;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);


        System.out.print("Enter Number of Items: ");
        int n = sc.nextInt();

       
        if (n <= 0) {
            System.out.println("Error: Number of items must be greater than 0.");
         
            return;
        }

       
        double[] prices = new double[n];

    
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

        System.out.print("Enter GST Percentage: ");
        double gst = sc.nextDouble();

        if (gst < 0) {
            System.out.println("Error: GST percentage cannot be negative.");
           
            return;
        }

      
        double[] gstPrices = addTax(prices, gst);

      
       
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

        System.out.println("==============================================");

      
    }
}