//Simulate a login system where the user has 5 atempts to enter the correct password.Use break to exit early if the password is correct.

package LabPractice;

import java.util.Scanner;

public class logAttempt {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String pass = "Ebrahim2020";
        String password;
        int maxAtempt = 5;

        for (int i = 0; i < maxAtempt; i++) {
            System.out.print("Enter password: ");
            password = input.nextLine();

            if (password.equals(pass)) {
                System.out.println("Login Successfull.");
                break;
            } else {
                if (i == maxAtempt - 1) {
                    System.out.println("You left 5 atempts .please try again letter.");
                } else {
                    System.out.println("password wromg.please try again.");
                }
            }

        }
    }
}
