/*A java program check if three integers can be the sides of a valid triangle. */

package LabPractice;

import java.util.Scanner;

public class triangleCheck {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter first side: ");
        int side1 = in.nextInt();

        System.out.print("Enter second side: ");
        int side2 = in.nextInt();

        System.out.print("Enter third side: ");
        int side3 = in.nextInt();

        if (side1 + side2 > side3 && side2 + side3 > side1 && side1 + side3 > side2) {
            System.out.println("The sides " + side1 + "," + side2 + "," + side3 + " can form a valid trianlge.");
        } else {
            System.out.println("The sides " + side1 + "," + side2 + "," + side3 + " can not form a valid trianlge.");
        }
    }
}
