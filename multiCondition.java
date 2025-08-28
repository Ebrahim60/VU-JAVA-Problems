/*A java programme that:
 * 1.Accept an integer n from user.
 * 2.Uses a for loop to print all odd number from 1 to n.
 * 3.if the number is divisible by 7, skip it using continue.
 * 4.if the number exceeds 50, stop the loop using break.
*/

package LabPractice;

import java.util.Scanner;

public class multiCondition {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter  Number: ");
        int n = input.nextInt();

        for (int i = 1; i <= n; i++) {

            if (i % 7 == 0) {
                continue;
            }
            if (i > 50) {
                break;
            }
            if (i % 2 != 0) {
                System.out.print(i + " ");
            }
        }
    }
}
