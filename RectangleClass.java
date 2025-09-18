package LabPractice;

import java.util.Scanner;

class Rectangle {

    private int length;
    private int width;

    public void setValue(int l, int w) {
        if (l > 0 && w > 0) {
            length = l;
            width = w;
        } else {
            System.out.println("Length and width must be positive.");
            System.exit(0);
        }
    }

    public int area() {
        return length * width;
    }

    public int perimeter() {
        return 2 * (length + width);
    }

    public void display() {
        System.out.println("\nRectangle Details:");
        System.out.println("Length    : " + length);
        System.out.println("Width     : " + width);
        System.out.println("Area      : " + area());
        System.out.println("Perimeter : " + perimeter());
    }
}

public class RectangleClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Rectangle r = new Rectangle();

        System.out.print("Enter Length: ");
        int length = sc.nextInt();

        System.out.print("Enter Width: ");
        int width = sc.nextInt();

        r.setValue(length, width);
        r.display();
    }
}
