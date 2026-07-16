package DAY7_PROJECT;


import java.util.Scanner;

public class ExpenseReport {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create a double array of size 7
        double[] expenses = new double[7];

        double totalSpending = 0;
        double averageSpending;
        double budgetLimit;
        int daysAboveBudget = 0;

        // Read expenses for 7 days
        for (int i = 0; i < 7; i++) {

            while (true) {
                System.out.print("Enter expense for Day " + (i + 1) + ": Rs. ");
                expenses[i] = sc.nextDouble();

                if (expenses[i] >= 0) {
                    break;
                } else {
                    System.out.println("Invalid expense! Expense cannot be negative.");
                }
            }
        }

        // Read daily budget limit
        while (true) {
            System.out.print("Enter Daily Budget Limit: Rs. ");
            budgetLimit = sc.nextDouble();

            if (budgetLimit >= 0) {
                break;
            } else {
                System.out.println("Invalid budget! Budget cannot be negative.");
            }
        }

        // Calculate total spending and count days above budget
        for (int i = 0; i < 7; i++) {

            totalSpending = totalSpending + expenses[i];

            if (expenses[i] > budgetLimit) {
                daysAboveBudget++;
            }
        }

        // Calculate average
        averageSpending = totalSpending / 7;

        // Display report
        System.out.println();
        System.out.println("==================================");
        System.out.println("        EXPENSE REPORT");
        System.out.println("==================================");

        System.out.println("Day-wise Expenses:");
        for (int i = 0; i < 7; i++) {
            System.out.printf("Day %d : Rs. %.2f%n", (i + 1), expenses[i]);
        }

        System.out.println("----------------------------------");
        System.out.printf("Total Spending           : Rs. %.2f%n", totalSpending);
        System.out.printf("Average Daily Spending   : Rs. %.2f%n", averageSpending);
        System.out.println("Days Above Budget        : " + daysAboveBudget);
        System.out.println("==================================");

        sc.close();
    }
}