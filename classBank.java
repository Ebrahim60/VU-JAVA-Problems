
/*A java program with a class name BankAccount. The class should contains fields for the account holders name,address,account number,balance .
 * Include a methode to display account details,a method to deposite amount and a method to withdraw amount.*/

package LabPractice;

import java.util.Scanner;

class BankAccount {
    String name;
    String address;
    int accountNumber;
    double balance = 0;

    void displayInfo() {
        System.out.println("\n-------- Account Information --------");
        System.out.println("Name           : " + name);
        System.out.println("Address        : " + address);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Balance        : $" + balance);
    }

    void depositAmount(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully.");
            displayInfo();
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    void withdrawAmount(double amount) {
        if (amount > balance) {
            System.out.println("Insufficient balance.");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount.");
        } else {
            balance -= amount;
            System.out.println(amount + " withdrawn successfully.");
            displayInfo();
        }
    }
}

public class classBank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        BankAccount account = new BankAccount();

        System.out.print("Enter Name: ");
        account.name = sc.nextLine();

        System.out.print("Enter Address: ");
        account.address = sc.nextLine();

        System.out.print("Enter Account Number: ");
        account.accountNumber = sc.nextInt();

        account.displayInfo();

        System.out.print("\nEnter Deposit Amount: ");
        double depositAmount = sc.nextDouble();
        account.depositAmount(depositAmount);

        System.out.print("\nEnter Withdraw Amount: ");
        double withdrawAmount = sc.nextDouble();
        account.withdrawAmount(withdrawAmount);

        sc.close();
    }
}