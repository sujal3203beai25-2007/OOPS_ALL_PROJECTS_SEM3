package DAY14_PROJECT;


import java.util.Scanner;

class Learner {
    String learnerId;
    String name;
    double courseFee;
    double amountPaid;
    int[] attendance = new int[7];

    // Constructor
    Learner(String learnerId, String name, double courseFee,
            double amountPaid, int[] attendance) {

        this.learnerId = learnerId;
        this.name = name;
        this.courseFee = courseFee;
        this.amountPaid = amountPaid;

        for (int i = 0; i < 7; i++) {
            this.attendance[i] = attendance[i];
        }
    }

    // Calculate Pending Fee
    double calculatePendingFee() {
        return courseFee - amountPaid;
    }

    // Calculate Attendance Percentage
    double calculateAttendancePercentage() {
        int present = 0;

        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                present++;
            }
        }

        return (present * 100.0) / 7;
    }

    // Check Certificate Eligibility
    String isCertificateEligible() {

        if (calculatePendingFee() > 0) {
            return "Not Eligible (Fee Pending)";
        }

        if (calculateAttendancePercentage() < 75) {
            return "Not Eligible (Attendance Shortage)";
        }

        return "Eligible";
    }

    // Display Learner Report
    void displayReport() {

        System.out.println("\nLEARNER REPORT");
        System.out.println("ID: " + learnerId);
        System.out.println("Name: " + name);
        System.out.printf("Pending Fee: Rs. %.2f\n", calculatePendingFee());
        System.out.printf("Attendance: %.2f%%\n", calculateAttendancePercentage());
        System.out.println("Certificate Eligibility: " + isCertificateEligible());
    }
}

public class LearnerDemo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        do {
            System.out.print("Enter Number of Learners: ");
            n = sc.nextInt();

            if (n <= 0) {
                System.out.println("Enter a valid number.");
            }

        } while (n <= 0);

        Learner[] learners = new Learner[n];

        for (int i = 0; i < n; i++) {

            System.out.println("\nEnter Details of Learner " + (i + 1));

            sc.nextLine();

            System.out.print("Learner ID: ");
            String id = sc.nextLine();

            System.out.print("Name: ");
            String name = sc.nextLine();

            double fee;

            do {
                System.out.print("Course Fee: ");
                fee = sc.nextDouble();

                if (fee < 0)
                    System.out.println("Fee cannot be negative.");

            } while (fee < 0);

            double paid;

            do {
                System.out.print("Amount Paid: ");
                paid = sc.nextDouble();

                if (paid < 0 || paid > fee)
                    System.out.println("Amount paid must be between 0 and course fee.");

            } while (paid < 0 || paid > fee);

            int[] attendance = new int[7];

            System.out.println("Enter Attendance for 7 Sessions (1 = Present, 0 = Absent)");

            for (int j = 0; j < 7; j++) {

                do {
                    System.out.print("Session " + (j + 1) + ": ");
                    attendance[j] = sc.nextInt();

                    if (attendance[j] != 0 && attendance[j] != 1)
                        System.out.println("Enter only 0 or 1.");

                } while (attendance[j] != 0 && attendance[j] != 1);
            }

            learners[i] = new Learner(id, name, fee, paid, attendance);
        }

        System.out.println("\n========== FINAL LEARNER REPORT ==========");

        for (int i = 0; i < n; i++) {
            learners[i].displayReport();
        }

        sc.close();
    }
}