//DAY11 => PROJECT 1

package DAY11_PROJECT;

import java.util.Scanner;

class BankAccount {
    int accountNumber;
    String holderName;
    double balance;

   
    void readData(Scanner sc) {

        System.out.print("Enter Account Number: ");
        accountNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Holder Name: ");
        holderName = sc.nextLine();

        
        do {
            System.out.print("Enter Opening Balance: ");
            balance = sc.nextDouble();

            if (balance < 0) {
                System.out.println("Opening balance cannot be negative.");
            }
        } while (balance < 0);
    }

    
    void deposit(double amount) {
        if (amount > 0) {
            balance = balance + amount;
            System.out.println("Deposit Successful.");
        } else {
            System.out.println("Invalid Deposit Amount.");
        }
    }

   
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid Withdrawal Amount.");
        } else if (amount > balance) {
            System.out.println("Insufficient Balance.");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal Successful.");
        }
    }


    void displayAccount() {
        System.out.println("\nACCOUNT SUMMARY");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Holder: " + holderName);
        System.out.printf("Final Balance: Rs. %.2f\n", balance);
    }
}

public class BankAccountDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

       
        BankAccount account1 = new BankAccount();
        BankAccount account2 = new BankAccount();

        System.out.println("Enter Details for Account 1");
        account1.readData(sc);

        System.out.print("Enter Deposit Amount: ");
        double deposit = sc.nextDouble();
        account1.deposit(deposit);

        System.out.print("Enter Withdrawal Amount: ");
        double withdraw = sc.nextDouble();
        account1.withdraw(withdraw);

        account1.displayAccount();

        System.out.println("\n--------------------------------");

        System.out.println("Enter Details for Account 2");
        account2.readData(sc);

        System.out.print("Enter Deposit Amount: ");
        deposit = sc.nextDouble();
        account2.deposit(deposit);

        System.out.print("Enter Withdrawal Amount: ");
        withdraw = sc.nextDouble();
        account2.withdraw(withdraw);

        account2.displayAccount();

       
    }
}