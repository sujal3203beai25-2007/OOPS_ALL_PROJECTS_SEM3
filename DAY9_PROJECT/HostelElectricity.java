package DAY9_PROJECT;


import java.util.Scanner;

public class HostelElectricity {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Step 1: Create a 4 x 7 integer array
        int[][] units = new int[4][7];
        int hostelTotal = 0;

        // Step 2: Read units using nested loops
        System.out.println("Enter electricity units for 4 rooms over 7 days:");

        for (int i = 0; i < 4; i++) {
            System.out.println("Room " + (i + 1) + ":");

            for (int j = 0; j < 7; j++) {
                while (true) {
                    System.out.print("Day " + (j + 1) + ": ");
                    units[i][j] = sc.nextInt();

                    // Validation: Units cannot be negative
                    if (units[i][j] >= 0) {
                        break;
                    } else {
                        System.out.println("Invalid input! Units cannot be negative. Enter again.");
                    }
                }
            }
        }

        System.out.println("\nWeekly Electricity Consumption:");

        // Step 3 & 4: Calculate room totals and hostel total
        for (int i = 0; i < 4; i++) {
            int roomTotal = 0;

            for (int j = 0; j < 7; j++) {
                roomTotal += units[i][j];
            }

            hostelTotal += roomTotal;

            // Step 5: Print room-wise weekly consumption
            System.out.println("Room " + (i + 1) + " Weekly Units: " + roomTotal);
        }

        // Step 6: Print overall hostel consumption
        System.out.println("Total Hostel Consumption: " + hostelTotal + " units");

        sc.close();
    }
}