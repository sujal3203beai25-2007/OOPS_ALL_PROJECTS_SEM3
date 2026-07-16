package DAY12_PROJECT;


import java.util.Scanner;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    // Step 2: Default Constructor
    Employee() {
        id = 0;
        name = "Not Assigned";
        department = "Not Assigned";
        salary = 0.0;
    }

    // Step 3: Two-Parameter Constructor
    Employee(String name, double salary) {
        this.id = 0;
        this.name = name;
        this.department = "Not Assigned";
        this.salary = salary;
    }

    // Step 4: Complete Parameterized Constructor
    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    // Display Method
    void displayEmployee() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.printf("Salary: Rs. %.2f\n", salary);
        System.out.println();
    }
}

public class EmployeeDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 5: Create one object using each constructor
        Employee emp1 = new Employee();

        System.out.print("Enter Name for Employee 2: ");
        String name = sc.nextLine();

        double salary;
        do {
            System.out.print("Enter Salary for Employee 2: ");
            salary = sc.nextDouble();

            if (salary < 0) {
                System.out.println("Salary cannot be negative.");
            }
        } while (salary < 0);

        Employee emp2 = new Employee(name, salary);

        System.out.print("\nEnter ID for Employee 3: ");
        int id = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.print("Enter Name: ");
        String name3 = sc.nextLine();

        System.out.print("Enter Department: ");
        String dept = sc.nextLine();

        double salary3;
        do {
            System.out.print("Enter Salary: ");
            salary3 = sc.nextDouble();

            if (salary3 < 0) {
                System.out.println("Salary cannot be negative.");
            }
        } while (salary3 < 0);

        Employee emp3 = new Employee(id, name3, dept, salary3);

        // Step 6: Display all objects
        System.out.println("\nEMPLOYEE DETAILS");

        System.out.println("Employee 1:");
        emp1.displayEmployee();

        System.out.println("Employee 2:");
        emp2.displayEmployee();

        System.out.println("Employee 3:");
        emp3.displayEmployee();

        sc.close();
    }
}