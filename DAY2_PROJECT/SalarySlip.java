//DAY2 => PROJECT 2

package DAY2_PROJECT;

import java.util.Scanner;

public class SalarySlip {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        double basicSalary;
        double hra, da, pf;
        double grossSalary, netSalary;

       
        System.out.print("Enter Basic Salary: ");
        basicSalary = sc.nextDouble();

        
        if (basicSalary < 0) {
            System.out.println("Error: Basic salary cannot be negative.");
            return;
        }

        
        hra = basicSalary * 20 / 100;
        da = basicSalary * 10 / 100;
        pf = basicSalary * 12 / 100;
        grossSalary = basicSalary + hra + da;
        netSalary = grossSalary - pf;

        System.out.println();
        System.out.println("=====================================");
        System.out.println("           SALARY SLIP");
        System.out.println("=====================================");
        System.out.printf("Basic Salary : Rs. %.2f\n", basicSalary);
        System.out.printf("HRA (20%%)    : Rs. %.2f\n", hra);
        System.out.printf("DA (10%%)     : Rs. %.2f\n", da);
        System.out.printf("PF (12%%)     : Rs. %.2f\n", pf);
        System.out.printf("Gross Salary : Rs. %.2f\n", grossSalary);
        System.out.printf("Net Salary   : Rs. %.2f\n", netSalary);
        System.out.println("=====================================");

        
    }
}