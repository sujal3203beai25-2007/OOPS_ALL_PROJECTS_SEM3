//DAY6 => PROJECT 2

package DAY6_PROJECT;

import java.util.Scanner;

public class CourierCharge {

  
    public static double calculateCharge(double weight) {
          return 50 + (weight * 20);
    }

    
    public static double calculateCharge(double weight, double distance) {
       return 50 + (weight * 20) + (distance * 1.45);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int deliveryType;
        double weight, distance, charge;

       
        System.out.println("===== DELIVERY TYPES =====");
        System.out.println("1. Local Delivery");
        System.out.println("2. Outstation Delivery");

      
        System.out.print("Enter Delivery Type (1 or 2): ");
        deliveryType = sc.nextInt();

       
        System.out.print("Enter Weight (kg): ");
        weight = sc.nextDouble();

      
        if (weight <= 0) {
            System.out.println("Error: Weight must be greater than 0.");
         
            return;
        }

        if (deliveryType == 1) {

           
            charge = calculateCharge(weight);

          
            System.out.println("=================================");
            System.out.println("        COURIER CHARGE");
            System.out.println("=================================");
            System.out.println("Delivery : Local");
            System.out.println("Weight   : " + weight + " kg");
            System.out.printf("Charge   : Rs. %.2f%n", charge);

        } else if (deliveryType == 2) {

         
            System.out.print("Enter Distance (km): ");
            distance = sc.nextDouble();

            if (distance <= 0) {
                System.out.println("Error: Distance must be greater than 0.");
               
                return;
            }

            charge = calculateCharge(weight, distance);

            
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

      
    }
}