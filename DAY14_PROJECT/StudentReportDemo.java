package DAY14_PROJECT;


import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int[] marks = new int[5];
    int attendance;

    // Constructor
    Student(int rollNo, String name, int[] marks, int attendance) {
        this.rollNo = rollNo;
        this.name = name;

        for (int i = 0; i < 5; i++) {
            this.marks[i] = marks[i];
        }

        this.attendance = attendance;
    }

    // Calculate Total
    int calculateTotal() {
        int total = 0;

        for (int i = 0; i < 5; i++) {
            total = total + marks[i];
        }

        return total;
    }

    // Calculate Average
    double calculateAverage() {
        return calculateTotal() / 5.0;
    }

    // Result
    String getResult() {
        for (int i = 0; i < 5; i++) {
            if (marks[i] < 35) {
                return "FAIL";
            }
        }
        return "PASS";
    }

    // Attendance Status
    String getAttendanceStatus() {
        if (attendance >= 75) {
            return "Satisfactory";
        } else {
            return "Shortage";
        }
    }

    // Display Report
    void displayReport() {
        System.out.printf("%d %s - Total: %d, Average: %.2f, Result: %s, Attendance: %s\n",
                rollNo,
                name,
                calculateTotal(),
                calculateAverage(),
                getResult(),
                getAttendanceStatus());
    }
}

public class StudentReportDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        do {
            System.out.print("Enter Number of Students: ");
            n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Enter a valid number.");
            }

        } while (n <= 0);

        Student[] students = new Student[n];

        // Create and Fill Objects
        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Details of Student " + (i + 1));

            System.out.print("Roll Number: ");
            int roll = sc.nextInt();

            sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            int[] marks = new int[5];

            System.out.println("Enter Marks of 5 Subjects:");

            for (int j = 0; j < 5; j++) {

                do {
                    System.out.print("Subject " + (j + 1) + ": ");
                    marks[j] = sc.nextInt();

                    if (marks[j] < 0 || marks[j] > 100) {
                        System.out.println("Marks must be between 0 and 100.");
                    }

                } while (marks[j] < 0 || marks[j] > 100);
            }

            int attendance;

            do {
                System.out.print("Attendance (%): ");
                attendance = sc.nextInt();

                if (attendance < 0 || attendance > 100) {
                    System.out.println("Attendance must be between 0 and 100.");
                }

            } while (attendance < 0 || attendance > 100);

            students[i] = new Student(roll, name, marks, attendance);
        }

        // Print Report
        System.out.println("\nCLASS REPORT");

        int classTotal = 0;

        for (int i = 0; i < n; i++) {
            students[i].displayReport();
            classTotal = classTotal + students[i].calculateTotal();
        }

        System.out.println("\nClass Total Marks = " + classTotal);

        sc.close();
    }
}