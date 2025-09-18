/*A java program to check a character is uppercase,lowercase,digit or special character. */
package LabPractice;

import java.util.Scanner;

public class checkCharacter {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.print("Enter a character: ");
        char ch = in.next().charAt(0); // for take only first character

        if (ch >= 'A' && ch <= 'Z') {
            System.out.println(ch + " : is Uppercase character.");
        } else if (ch >= 'a' && ch <= 'z') {
            System.out.println(ch + " : is Lowercase character.");
        } else if (ch >= '0' && ch <= '9') {
            System.out.println(ch + " : is Digit character.");
        } else {
            System.out.println(ch + " : is Special character.");
        }

        // we can also use java built in method to check the character.

        /*
         * if (Character.isUpperCase(ch)) {
         * System.out.println(ch + " : is Uppercase character.");
         * } else if (Character.isLowerCase(ch)) {
         * System.out.println(ch + " : is Lowercase character.");
         * } else if (Character.isDigit(ch)) {
         * System.out.println(ch + " : is Digit character.");
         * } else {
         * System.out.println(ch + " : is Special character.");
         * }
         */
    }
}
