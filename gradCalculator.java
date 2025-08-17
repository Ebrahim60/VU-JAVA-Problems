/*Create a program that takes a student's score (0–100) and prints the corresponding grade: 
  	A: 90–100
	B: 80–89
	C: 70–79
	D: 60–69
	F: below 60
Use if-else statements to determine the grade.

*/

package LabPractice;

import java.util.Scanner;

public class gradCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter your score: ");
        int score = input.nextInt();

        if (score <= 100 && score >= 90) {
            System.out.println("A");
        } else if (score >= 80 && score < 90) {
            System.out.println("B");
        } else if (score >= 70 && score < 80) {
            System.out.println("C");
        } else if (score >= 60 && score < 70) {
            System.out.println("D");
        } else if (score >= 0 && score < 60) {
            System.out.println("F");
        } else {
            System.out.println("Invalid Score.Score should be (0-100)");
        }
    }
}
