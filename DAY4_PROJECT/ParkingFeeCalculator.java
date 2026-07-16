package DAY4_PROJECT;

import java.util.Scanner;

public class ParkingFeeCalculator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int vehicleType;
        int parkingHours;
        int fee = 0;
        String vehicleName = "";

        // Display vehicle types
        System.out.println("===== VEHICLE TYPES =====");
        System.out.println("1. Two-Wheeler");
        System.out.println("2. Car");

        // Read input
        System.out.print("Enter Vehicle Type (1 or 2): ");
        vehicleType = sc.nextInt();

        System.out.print("Enter Parking Hours (1-12): ");
        parkingHours = sc.nextInt();

        // Validate parking hours
        if (parkingHours < 1 || parkingHours > 12) {
            System.out.println("Error: Parking hours must be between 1 and 12.");
            sc.close();
            return;
        }

        // Calculate fee
        switch (vehicleType) {

            case 1:
                vehicleName = "Two-Wheeler";

                if (parkingHours == 1) {
                    fee = 10;
                } else {
                    fee = 10 + (parkingHours - 1) * 5;
                }
                break;

            case 2:
                vehicleName = "Car";

                if (parkingHours == 1) {
                    fee = 20;
                } else {
                    fee = 20 + (parkingHours - 1) * 10;
                }
                break;

            default:
                System.out.println("Error: Invalid vehicle type.");
                sc.close();
                return;
        }

        // Display result
        System.out.println();
        System.out.println("==============================");
        System.out.println("        PARKING FEE");
        System.out.println("==============================");
        System.out.println("Vehicle : " + vehicleName);
        System.out.println("Hours   : " + parkingHours);
        System.out.println("Fee     : Rs. " + fee);
        System.out.println("==============================");

        sc.close();
    }
}