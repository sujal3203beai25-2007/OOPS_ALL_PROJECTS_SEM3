package DAY6_PROJECT;

import java.util.Scanner;

public class ElectricityEstimate {

    // Per-unit electricity rate
    static final double RATE_PER_UNIT = 6.0;

    // Method for Hostel Room
    public static double calculateBill(int units) {
        return units * RATE_PER_UNIT;
    }

    // Overloaded Method for Laboratory
    public static double calculateBill(int units, double equipmentCharge) {
        return (units * RATE_PER_UNIT) + equipmentCharge;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        int units;
        double equipmentCharge;
        double energyCharge;
        double totalBill;

        // Display menu
        System.out.println("===== CONSUMER TYPES =====");
        System.out.println("1. Hostel Room");
        System.out.println("2. Laboratory");

        System.out.print("Enter Consumer Type (1 or 2): ");
        choice = sc.nextInt();

        System.out.print("Enter Units Consumed: ");
        units = sc.nextInt();

        // Validation
        if (units < 0) {
            System.out.println("Error: Units cannot be negative.");
            sc.close();
            return;
        }

        switch (choice) {

            case 1:

                totalBill = calculateBill(units);

                System.out.println();
                System.out.println("==================================");
                System.out.println("    ELECTRICITY ESTIMATE");
                System.out.println("==================================");
                System.out.println("Type           : Hostel Room");
                System.out.printf("Energy Charge  : Rs. %.2f%n", totalBill);
                System.out.printf("Total Cost     : Rs. %.2f%n", totalBill);
                break;

            case 2:

                System.out.print("Enter Fixed Equipment Charge: ");
                equipmentCharge = sc.nextDouble();

                if (equipmentCharge < 0) {
                    System.out.println("Error: Equipment charge cannot be negative.");
                    sc.close();
                    return;
                }

                energyCharge = units * RATE_PER_UNIT;
                totalBill = calculateBill(units, equipmentCharge);

                System.out.println();
                System.out.println("==================================");
                System.out.println("    ELECTRICITY ESTIMATE");
                System.out.println("==================================");
                System.out.println("Type             : Laboratory");
                System.out.printf("Energy Charge    : Rs. %.2f%n", energyCharge);
                System.out.printf("Equipment Charge : Rs. %.2f%n", equipmentCharge);
                System.out.printf("Total Cost       : Rs. %.2f%n", totalBill);
                break;

            default:
                System.out.println("Error: Invalid consumer type.");
        }

        sc.close();
    }
}