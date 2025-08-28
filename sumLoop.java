//Accept a number n and use a for loopm to calculate the sum of the n natural number

package LabPractice;

import java.util.Scanner;

public class sumLoop {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        System.out.println(sum);
    }
}
