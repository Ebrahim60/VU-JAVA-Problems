//Write a Java program that takes three integer inputs and determines which one is the largest using nested if statements

package LabPractice;

import java.util.Scanner;

public class largestThree {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter Three Numbers : ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        if (num1 >= num2) {
            if (num1 >= num3) {
                System.out.println("Largest number is: " + num1);
            } else {
                System.out.println("Largest number is: " + num3);
            }
        } else {
            if (num2 >= num3) {
                System.out.println("Largest number is: " + num2);
            } else {
                System.out.println("Largest number is: " + num3);
            }
        }

    }

}
