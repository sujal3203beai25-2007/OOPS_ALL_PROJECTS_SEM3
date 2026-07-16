package DAY6_PROJECT;

import java.util.Scanner;

public class CourierCharge {

    // Overloaded method for Local Delivery
    public static double calculateCharge(double weight) {
        // Fixed Formula:
        // Rs. 50 base charge + Rs. 20 per kg
        return 50 + (weight * 20);
    }

    // Overloaded method for Outstation Delivery
    public static double calculateCharge(double weight, double distance) {
        // Fixed Formula:
        // Rs. 50 base charge + Rs. 20 per kg + Rs. 1.45 per km
        return 50 + (weight * 20) + (distance * 1.45);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int deliveryType;
        double weight, distance, charge;

        // Display delivery types
        System.out.println("===== DELIVERY TYPES =====");
        System.out.println("1. Local Delivery");
        System.out.println("2. Outstation Delivery");

        // Read delivery type
        System.out.print("Enter Delivery Type (1 or 2): ");
        deliveryType = sc.nextInt();

        // Read weight
        System.out.print("Enter Weight (kg): ");
        weight = sc.nextDouble();

        // Validation
        if (weight <= 0) {
            System.out.println("Error: Weight must be greater than 0.");
            sc.close();
            return;
        }

        if (deliveryType == 1) {

            // Local Delivery
            charge = calculateCharge(weight);

            System.out.println();
            System.out.println("=================================");
            System.out.println("        COURIER CHARGE");
            System.out.println("=================================");
            System.out.println("Delivery : Local");
            System.out.println("Weight   : " + weight + " kg");
            System.out.printf("Charge   : Rs. %.2f%n", charge);

        } else if (deliveryType == 2) {

            // Read distance
            System.out.print("Enter Distance (km): ");
            distance = sc.nextDouble();

            if (distance <= 0) {
                System.out.println("Error: Distance must be greater than 0.");
                sc.close();
                return;
            }

            charge = calculateCharge(weight, distance);

            System.out.println();
            System.out.println("=================================");
            System.out.println("        COURIER CHARGE");
            System.out.println("=================================");
            System.out.println("Delivery : Outstation");
            System.out.println("Weight   : " + weight + " kg");
            System.out.println("Distance : " + distance + " km");
            System.out.printf("Charge   : Rs. %.2f%n", charge);

        } else {
            System.out.println("Error: Invalid Delivery Type.");
        }

        sc.close();
    }
}