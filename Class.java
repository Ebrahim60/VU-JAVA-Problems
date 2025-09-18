/*A java program for a candidate class with attribute roll number, name, score, and remarks.Include method assign_remarks() to set remarks base on score
 * (>=50="Selected" , else "Not Selected") and display to print details.*/

package LabPractice;

import java.util.Scanner;

class Candidate {
    int RNO;
    String name;
    int score;
    String remarks;

    void assign_remarks() {
        if (score >= 50) {
            remarks = "selected";
        } else {
            remarks = "Not Selected.";
        }
    }

    void display() {

        System.out.println("\nCandidate Details\n");
        System.out.println("Roll Number: " + RNO);
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
        System.out.println("Remarks: " + remarks);
    }
}

public class Class {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Candidate c = new Candidate();

        System.out.print("Enter Roll Number: ");
        c.RNO = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Name: ");
        c.name = sc.nextLine();

        System.out.print("Enter Score: ");
        c.score = sc.nextInt();

        c.assign_remarks();
        c.display();
    }
}