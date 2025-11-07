package com.atm;

import java.util.Scanner;

public class ATMMain {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Account account = new Account(10000); // initial balance
        ATMOperations atm = new ATMOperationsImpl(account);

        int userPin = 1234;
        System.out.println("******** Welcome to Java ATM ********");
        System.out.print("Enter your ATM PIN: ");
        int enteredPin = sc.nextInt();

        if (enteredPin == userPin) {
            while (true) {
                System.out.println("\n========= ATM MENU =========");
                System.out.println("1. View Balance");
                System.out.println("2. Deposit Amount");
                System.out.println("3. Withdraw Amount");
                System.out.println("4. Exit");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.viewBalance();
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: ");
                        double depositAmt = sc.nextDouble();
                        atm.deposit(depositAmt);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: ");
                        double withdrawAmt = sc.nextDouble();
                        atm.withdraw(withdrawAmt);
                        break;
                    case 4:
                        System.out.println("Thank you for using Java ATM. Goodbye!");
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice! Please try again.");
                }
            }
        } else {
            System.out.println("Incorrect PIN. Access Denied!");
        }

        sc.close();
    }
}
