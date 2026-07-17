//DAY5 => PROJECT 1

package DAY5_PROJECT;

import java.util.Scanner;

public class FitnessReport {

   
    public static double calculateBMI(double weight, double height) {
        return weight / (height * height);
    }

   
    public static String getBMICategory(double bmi) {

        if (bmi < 18.5) {
            return "Underweight";
        } else if (bmi < 25) {
            return "Normal";
        } else if (bmi < 30) {
            return "Overweight";
        } else {
            return "Obese";
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        System.out.print("Enter Weight (kg): ");
        double weight = sc.nextDouble();

        System.out.print("Enter Height (metres): ");
        double height = sc.nextDouble();

       
        if (weight <= 0 || height <= 0) {
            System.out.println("Error: Weight and height must be greater than zero.");
            sc.close();
            return;
        }

       
        double bmi = calculateBMI(weight, height);
        String category = getBMICategory(bmi);

     
        
        System.out.println("========================================");
        System.out.println("          FITNESS REPORT");
        System.out.println("========================================");
        System.out.printf("BMI            : %.2f%n", bmi);
        System.out.println("Category       : " + category);

        
        if (category.equals("Underweight")) {
            System.out.println("Recommendation : Increase nutritious food intake and exercise regularly.");
        } else if (category.equals("Normal")) {
            System.out.println("Recommendation : Maintain regular exercise and balanced diet.");
        } else if (category.equals("Overweight")) {
            System.out.println("Recommendation : Exercise regularly and reduce calorie intake.");
        } else {
            System.out.println("Recommendation : Consult a healthcare professional and follow a fitness plan.");
        }

        System.out.println("========================================");

      
    }
}
