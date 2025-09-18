/*A java program to count the number of digit of an integer value. */

package LabPractice;

import java.util.Scanner;

public class countDigit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int num = in.nextInt();

        int temp = Math.abs(num);
        int count = 0;

        if (temp == 0) {
            count = 1;
        } else {
            while (temp > 0) {
                temp = temp / 10;
                count++;
            }
        }

        System.out.println(num + " = " + count + " digit.");
    }
}
