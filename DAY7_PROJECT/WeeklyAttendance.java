//DAY7 => PROJECT 3

package DAY7_PROJECT;

import java.util.Scanner;

public class WeeklyAttendance {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        
        int[] attendance = new int[7];

        int presentDays = 0;
        int absentDays;
        double attendancePercentage;

  
        for (int i = 0; i < 7; i++) {

            while (true) {
                System.out.print("Enter attendance for Day " + (i + 1) + " (1 = Present, 0 = Absent): ");
                attendance[i] = sc.nextInt();

       
                if (attendance[i] == 0 || attendance[i] == 1) {
                    break;
                } else {
                    System.out.println("Invalid input! Please enter only 0 or 1.");
                }
            }
        }

    
        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                presentDays++;
            }
        }

 
        absentDays = 7 - presentDays;
        attendancePercentage = (presentDays * 100.0) / 7;

        
      
        System.out.println("==================================");
        System.out.println("      WEEKLY ATTENDANCE");
        System.out.println("==================================");

        System.out.println("Day-wise Attendance:");
        for (int i = 0; i < 7; i++) {
            if (attendance[i] == 1) {
                System.out.println("Day " + (i + 1) + " : Present");
            } else {
                System.out.println("Day " + (i + 1) + " : Absent");
            }
        }

        System.out.println("----------------------------------");
        System.out.println("Present Days : " + presentDays);
        System.out.println("Absent Days  : " + absentDays);
        System.out.printf("Attendance   : %.2f%%%n", attendancePercentage);
        System.out.println("==================================");

      }
}
