//DAY8 => PROJECT 1

package DAY8_PROJECT;

import java.util.Scanner;

public class ClassAttendance {

    static Scanner sc = new Scanner(System.in);

  
    public static void readAttendance(double[] values) {

        for (int i = 0; i < values.length; i++) {

            while (true) {
                System.out.print("Enter attendance of Student " + (i + 1) + " (0-100): ");
                values[i] = sc.nextDouble();

             
                if (values[i] >= 0 && values[i] <= 100) {
                    break;
                } else {
                    System.out.println("Invalid attendance! Please enter a value between 0 and 100.");
                }
            }
        }
    }

    public static double calculateAverage(double[] values) {

        double total = 0;

        for (int i = 0; i < values.length; i++) {
            total = total + values[i];
        }

        return total / values.length;
    }

    public static int countShortage(double[] values, double limit) {

        int count = 0;

        for (int i = 0; i < values.length; i++) {
            if (values[i] < limit) {
                count++;
            }
        }

        return count;
    }

    public static void main(String[] args) {

      
        System.out.print("Enter Number of Students: ");
        int n = sc.nextInt();

     
        if (n <= 0) {
            System.out.println("Error: Number of students must be greater than 0.");
            return;
        }

        double[] attendance = new double[n];

       
        readAttendance(attendance);

        double average = calculateAverage(attendance);
        int shortage = countShortage(attendance, 75);

       
        System.out.println("==================================");
        System.out.println("      CLASS ATTENDANCE");
        System.out.println("==================================");

        System.out.println("Attendance Percentages:");
        for (int i = 0; i < attendance.length; i++) {
            System.out.printf("Student %d : %.2f%%%n", (i + 1), attendance[i]);
        }

        System.out.println("----------------------------------");
        System.out.printf("Class Average       : %.2f%%%n", average);
        System.out.println("Students Below 75% : " + shortage);
        System.out.println("==================================");

       
    }
}