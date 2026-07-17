// DAY11 => PROJECT 3

package DAY11_PROJECT;
import java.util.Scanner;

class Student {
    int rollNo;
    String name;
    int marks;
    int attendance;
    String result;

  
    void readData(Scanner sc) {

        System.out.print("Enter Roll Number: ");
        rollNo = sc.nextInt();
        sc.nextLine(); 

        System.out.print("Enter Name: ");
        name = sc.nextLine();

       
        do {
            System.out.print("Enter Marks (0-100): ");
            marks = sc.nextInt();

            if (marks < 0 || marks > 100) {
                System.out.println("Invalid! Marks should be between 0 and 100.");
            }
        } while (marks < 0 || marks > 100);

       
        do {
            System.out.print("Enter Attendance (0-100): ");
            attendance = sc.nextInt();

            if (attendance < 0 || attendance > 100) {
                System.out.println("Invalid! Attendance should be between 0 and 100.");
            }
        } while (attendance < 0 || attendance > 100);

        sc.nextLine(); 
    }

    
    void calculateResult() {
        if (marks >= 40) {
            result = "PASS";
        } else {
            result = "FAIL";
        }
    }

   
    void displayProfile() {
        System.out.println(rollNo + " - " + name +
                " - Marks: " + marks +
                " - Attendance: " + attendance + "%" +
                " - " + result);
    }
}

public class StudentDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n;

        do {
            System.out.print("Enter Number of Students (minimum 3): ");
            n = sc.nextInt();

            if (n < 3) {
                System.out.println("Please enter at least 3 students.");
            }
        } while (n < 3);

        Student[] students = new Student[n];

      
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Details of Student " + (i + 1));

            students[i] = new Student();
            students[i].readData(sc);
            students[i].calculateResult();
        }

       
        System.out.println("\nSTUDENT PROFILES");

        for (int i = 0; i < n; i++) {
            students[i].displayProfile();
        }

       
    }
}