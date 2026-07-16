package DAY6_PROJECT;

import java.util.Scanner;

public class AreaCalculator {

    // Method for Square
    public static double area(double side) {
        return side * side;
    }

    // Method for Rectangle
    public static double area(double length, double width) {
        return length * width;
    }

    // Method for Circle
    public static double area(int radius) {
        return 3.14159 * radius * radius;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int choice;
        double side, length, width, result;
        int radius;

        // Display menu
        System.out.println("===== AREA CALCULATOR =====");
        System.out.println("1. Square");
        System.out.println("2. Rectangle");
        System.out.println("3. Circle");

        System.out.print("Enter Your Choice (1-3): ");
        choice = sc.nextInt();

        switch (choice) {

            case 1:

                System.out.print("Enter Side: ");
                side = sc.nextDouble();

                if (side <= 0) {
                    System.out.println("Error: Side must be greater than 0.");
                    sc.close();
                    return;
                }

                result = area(side);

                System.out.println();
                System.out.println("========== AREA RESULT ==========");
                System.out.println("Shape : Square");
                System.out.printf("Area  : %.2f square units%n", result);
                break;

            case 2:

                System.out.print("Enter Length: ");
                length = sc.nextDouble();

                System.out.print("Enter Width: ");
                width = sc.nextDouble();

                if (length <= 0 || width <= 0) {
                    System.out.println("Error: Length and Width must be greater than 0.");
                    sc.close();
                    return;
                }

                result = area(length, width);

                System.out.println();
                System.out.println("========== AREA RESULT ==========");
                System.out.println("Shape : Rectangle");
                System.out.printf("Area  : %.2f square units%n", result);
                break;

            case 3:

                System.out.print("Enter Radius: ");
                radius = sc.nextInt();

                if (radius <= 0) {
                    System.out.println("Error: Radius must be greater than 0.");
                    sc.close();
                    return;
                }

                result = area(radius);

                System.out.println();
                System.out.println("========== AREA RESULT ==========");
                System.out.println("Shape : Circle");
                System.out.printf("Area  : %.2f square units%n", result);
                break;

            default:
                System.out.println("Invalid Choice.");
        }

        sc.close();
    }
}