package DAY13_PROJECT;

import java.util.Scanner;

class Session {
    String topic;
    int duration;
    String trainer;
    String room;

    // Step 2: Complete Constructor
    Session(String topic, int duration, String trainer, String room) {
        this.topic = topic;
        this.duration = duration;
        this.trainer = trainer;
        this.room = room;
    }

    // Step 3 & 4: Constructor with Topic and Duration
    Session(String topic, int duration) {
        this(topic, duration, "Not Assigned", "Not Assigned");
    }

    // Constructor with Topic only
    Session(String topic) {
        this(topic, 1);
    }

    // Display Method
    void displaySession() {
        System.out.println("\nSESSION DETAILS");
        System.out.println("Topic: " + topic);
        System.out.println("Duration: " + duration + " hours");
        System.out.println("Trainer: " + trainer);
        System.out.println("Room: " + room);
    }
}

public class SessionDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Object 1 - Topic only
        System.out.print("Enter Topic for Session 1: ");
        String topic1 = sc.nextLine();

        Session s1 = new Session(topic1);

        // Object 2 - Topic and Duration
        System.out.print("\nEnter Topic for Session 2: ");
        String topic2 = sc.nextLine();

        int duration2;
        do {
            System.out.print("Enter Duration (hours): ");
            duration2 = sc.nextInt();

            if (duration2 <= 0) {
                System.out.println("Duration must be greater than 0.");
            }
        } while (duration2 <= 0);

        sc.nextLine();

        Session s2 = new Session(topic2, duration2);

        // Object 3 - Complete Details
        System.out.println("\nEnter Complete Details for Session 3");

        System.out.print("Topic: ");
        String topic3 = sc.nextLine();

        int duration3;
        do {
            System.out.print("Duration (hours): ");
            duration3 = sc.nextInt();

            if (duration3 <= 0) {
                System.out.println("Duration must be greater than 0.");
            }
        } while (duration3 <= 0);

        sc.nextLine();

        System.out.print("Trainer: ");
        String trainer = sc.nextLine();

        System.out.print("Room: ");
        String room = sc.nextLine();

        Session s3 = new Session(topic3, duration3, trainer, room);

        // Display all objects
        System.out.println("\nSESSION RECORDS");

        s1.displaySession();
        s2.displaySession();
        s3.displaySession();

        sc.close();
    }
}