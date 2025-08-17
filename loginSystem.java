/* Create a program that asks the user to enter a username and password. If both match predefined values, print "Login successful",
 otherwise print "Invalid credentials*/

package LabPractice;

import java.util.Scanner;

public class loginSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String user = "admin123";
        String pass = "Admin123";

        System.out.print("Enter username: ");
        String username = input.nextLine();

        System.out.print("Enter Password: ");
        String password = input.nextLine();

        if (username.equals(user) && password.equals(pass)) {
            System.out.println("Login Successful.");
        } else {
            System.out.println("Invalid Credentials.");
        }
    }

}
