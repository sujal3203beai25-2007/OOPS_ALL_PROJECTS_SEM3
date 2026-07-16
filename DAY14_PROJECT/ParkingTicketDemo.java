package DAY14_PROJECT;


import java.util.Scanner;

class Vehicle {
    String vehicleNumber;
    int vehicleType;
    int hours;

    // Constructor
    Vehicle(String vehicleNumber, int vehicleType, int hours) {
        this.vehicleNumber = vehicleNumber;
        this.vehicleType = vehicleType;
        this.hours = hours;
    }
}

class ParkingTicket {
    Vehicle vehicle;
    double fee;

    // Constructor
    ParkingTicket(Vehicle vehicle) {
        this.vehicle = vehicle;
        calculateFee();
    }

    // Calculate Parking Fee
    void calculateFee() {

        if (vehicle.vehicleType == 1) {
            // Two-Wheeler
            if (vehicle.hours <= 2)
                fee = 10;
            else
                fee = 10 + (vehicle.hours - 2) * 10;
        }
        else if (vehicle.vehicleType == 2) {
            // Car
            if (vehicle.hours <= 2)
                fee = 30;
            else
                fee = 30 + (vehicle.hours - 2) * 20;
        }
        else {
            // Bus/Truck
            if (vehicle.hours <= 2)
                fee = 50;
            else
                fee = 50 + (vehicle.hours - 2) * 30;
        }
    }

    // Display Ticket
    void displayTicket(int ticketNo) {

        String type = "";

        if (vehicle.vehicleType == 1)
            type = "Two-wheeler";
        else if (vehicle.vehicleType == 2)
            type = "Car";
        else
            type = "Bus/Truck";

        System.out.println("TICKET " + ticketNo);
        System.out.println("Vehicle Number : " + vehicle.vehicleNumber);
        System.out.println("Vehicle Type   : " + type);
        System.out.println("Hours          : " + vehicle.hours);
        System.out.printf("Fee            : Rs. %.2f\n", fee);
        System.out.println();
    }
}

public class ParkingTicketDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        do {
            System.out.print("Enter Number of Vehicles: ");
            n = sc.nextInt();

            if (n <= 0)
                System.out.println("Enter a valid number.");
        } while (n <= 0);

        ParkingTicket[] tickets = new ParkingTicket[n];

        double totalRevenue = 0;

        // Create Ticket Objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nVehicle " + (i + 1));

            sc.nextLine();

            System.out.print("Vehicle Number: ");
            String number = sc.nextLine();

            int type;

            do {
                System.out.print("Vehicle Type (1-Two Wheeler, 2-Car, 3-Bus/Truck): ");
                type = sc.nextInt();

                if (type < 1 || type > 3)
                    System.out.println("Invalid vehicle type.");
            } while (type < 1 || type > 3);

            int hours;

            do {
                System.out.print("Parking Hours: ");
                hours = sc.nextInt();

                if (hours <= 0)
                    System.out.println("Hours must be greater than 0.");
            } while (hours <= 0);

            Vehicle vehicle = new Vehicle(number, type, hours);
            tickets[i] = new ParkingTicket(vehicle);

            totalRevenue += tickets[i].fee;
        }

        // Display Tickets
        System.out.println("\nPARKING TICKETS");

        for (int i = 0; i < n; i++) {
            tickets[i].displayTicket(i + 1);
        }

        System.out.printf("Total Revenue: Rs. %.2f\n", totalRevenue);

        sc.close();
    }
}