//DAY12 => PROJECT 2

package DAY12_PROJECT;

import java.util.Scanner;

class Enrollment {
    String enrollmentId;
    String learnerName;
    String courseName;
    double fee;
    String paymentStatus;

   
    Enrollment(String enrollmentId, String learnerName,
               String courseName, double fee, String paymentStatus) {

        this.enrollmentId = enrollmentId;
        this.learnerName = learnerName;
        this.courseName = courseName;
        this.fee = fee;
        this.paymentStatus = paymentStatus;
    }

  
    Enrollment(String enrollmentId, String learnerName,
               String courseName, double fee) {

        this(enrollmentId, learnerName, courseName, fee, "Pending");
    }


    void displayEnrollment() {
        System.out.println("\nENROLLMENT RECORD");
        System.out.println("ID: " + enrollmentId);
        System.out.println("Learner: " + learnerName);
        System.out.println("Course: " + courseName);
        System.out.printf("Fee: Rs. %.2f\n", fee);
        System.out.println("Payment Status: " + paymentStatus);
    }
}

public class EnrollmentDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

      
        System.out.println("Enter Details for Enrollment 1");

        System.out.print("Enrollment ID: ");
        String id1 = sc.nextLine();

        System.out.print("Learner Name: ");
        String learner1 = sc.nextLine();

        System.out.print("Course Name: ");
        String course1 = sc.nextLine();

        double fee1;
        do {
            System.out.print("Fee: ");
            fee1 = sc.nextDouble();

            if (fee1 < 0) {
                System.out.println("Fee cannot be negative.");
            }
        } while (fee1 < 0);

        sc.nextLine();

        Enrollment e1 = new Enrollment(id1, learner1, course1, fee1);


        System.out.println("\nEnter Details for Enrollment 2");

        System.out.print("Enrollment ID: ");
        String id2 = sc.nextLine();

        System.out.print("Learner Name: ");
        String learner2 = sc.nextLine();

        System.out.print("Course Name: ");
        String course2 = sc.nextLine();

        double fee2;
        do {
            System.out.print("Fee: ");
            fee2 = sc.nextDouble();

            if (fee2 < 0) {
                System.out.println("Fee cannot be negative.");
            }
        } while (fee2 < 0);

        sc.nextLine();

        System.out.print("Payment Status: ");
        String status = sc.nextLine();

        Enrollment e2 = new Enrollment(id2, learner2, course2, fee2, status);

  
        e1.displayEnrollment();
        e2.displayEnrollment();

       
    }
}