/*A java program to perform addition, subtraction, multiplication, division between two numbers by creation a user defined method. */

package LabPractice;

import java.util.Scanner;

public class multiOperator {
    public void Calculation(int n1, int n2) {

        int addition = n1 + n2;
        int subtraction = n1 - n2;
        int multiplication = n1 * n2;

        System.out.println("\nAddition: " + addition);
        System.out.println("Subtraction: " + subtraction);
        System.out.println("Multiplication: " + multiplication);

        if (n2 != 0) {
            int division = n1 / n2;
            System.out.println("Division: " + division);
        } else {
            System.out.println("Division: Cannot divide by zero!");
        }
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        multiOperator cl = new multiOperator();

        System.out.print("Enter first number: ");
        int num1 = in.nextInt();

        System.out.print("Enter second number: ");
        int num2 = in.nextInt();

        cl.Calculation(num1, num2);

    }
}
