/*A java program to swap two numbers */

package LabPractice;

import java.util.Scanner;

public class swapping {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        int temp;

        System.out.print("Enter First Number: ");
        int num1 = in.nextInt();

        System.out.print("Enter Second Number: ");
        int num2 = in.nextInt();

        System.out.println("\nNumbers Before Swapping\nNumber-1: " + num1 + "\nNumber-2: " + num2);

        temp = num1;
        num1 = num2;
        num2 = temp;

        /*
         * If we want to swap without using temp variable.then this system:
         * num1=num1+num2;
         * num2=num1-num2;
         * num1=num1-num2;
         */

        System.out.println("\nNumbers After Swapping\nNumber-1: " + num1 + "\nNumber-2: " + num2);

    }

}
