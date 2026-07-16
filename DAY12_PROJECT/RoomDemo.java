package DAY12_PROJECT;

import java.util.Scanner;

class Room {
    int roomNumber;
    String roomType;
    double dailyRate;
    boolean available;

    // Step 2: Parameterized Constructor
    Room(int roomNumber, String roomType, double dailyRate, boolean available) {
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.dailyRate = dailyRate;
        this.available = available;
    }

    // Step 3 & 4: Book Room
    void bookRoom(int days) {
        if (!available) {
            System.out.println("Room " + roomNumber + " is already booked.");
            return;
        }

        double amount = dailyRate * days;
        available = false;

        System.out.println("\nBOOKING DETAILS");
        System.out.println("Room: " + roomNumber + " - " + roomType);
        System.out.println("Days: " + days);
        System.out.printf("Total Amount: Rs. %.2f\n", amount);
        System.out.println("Status: Booked");
    }

    // Display Room Status
    void displayRoom() {
        System.out.println("\nRoom Number: " + roomNumber);
        System.out.println("Room Type: " + roomType);
        System.out.printf("Daily Rate: Rs. %.2f\n", dailyRate);

        if (available) {
            System.out.println("Availability: Available");
        } else {
            System.out.println("Availability: Booked");
        }
    }
}

public class RoomDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 5: Create multiple room objects
        Room room1 = new Room(305, "Deluxe", 2500, true);
        Room room2 = new Room(401, "Suite", 4000, true);

        int days;

        // Booking Room 1
        System.out.print("Enter Stay Days for Room 305: ");
        do {
            days = sc.nextInt();

            if (days <= 0) {
                System.out.println("Days must be greater than 0.");
            }
        } while (days <= 0);

        room1.bookRoom(days);

        // Invalid booking attempt
        room1.bookRoom(2);

        // Booking Room 2
        System.out.print("\nEnter Stay Days for Room 401: ");
        do {
            days = sc.nextInt();

            if (days <= 0) {
                System.out.println("Days must be greater than 0.");
            }
        } while (days <= 0);

        room2.bookRoom(days);

        System.out.println("\nROOM STATUS");
        room1.displayRoom();
        room2.displayRoom();

        sc.close();
    }
}