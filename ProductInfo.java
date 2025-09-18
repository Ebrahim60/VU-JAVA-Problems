/*A java program to take product name, product id, price and quantity as input and use a user-defined method to display the product details along with the total price. */

package LabPractice;

import java.util.Scanner;

public class ProductInfo {

    public void DisplayInfo(String n, int i, double p, int q) {

        double totalPrice = q * p;

        System.out.println("\n.............Product Information.............");

        System.out.println("Name: " + n);
        System.out.println("ID: " + i);
        System.out.println("Price: " + p);
        System.out.println("Quantity: " + q);
        System.out.println("Total Price: " + totalPrice);

    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        ProductInfo sc = new ProductInfo();

        System.out.print("Enter Product Name: ");
        String name = in.nextLine();

        System.out.print("Enter Product ID: ");
        int id = in.nextInt();

        System.out.print("Enter Product Price: ");
        double price = in.nextDouble();

        System.out.print("Enter Product Quantity: ");
        int quantity = in.nextInt();

        sc.DisplayInfo(name, id, price, quantity);
    }
}
