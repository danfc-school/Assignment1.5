package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please enter a 4-digit Octal number:");
        int octInput = sc.nextInt();

        System.out.println("\nOctal Number:" + octInput);

        //Digits
        int d1 = octInput / 1000;
        int d2 = (octInput / 100) % 10;
        int d3 = (octInput / 10) % 10;
        int d4 = octInput % 10;

        //Weights
        int w1 = d1 * (int)Math.pow(8, 3);
        int w2 = d2 * (int)Math.pow(8, 2);
        int w3 = d3 * (int)Math.pow(8, 1);
        int w4 = d4 * (int)Math.pow(8, 0);

        //Prints
        System.out.println("\nFirst Digit: " + d1);
        System.out.println("Weighted First Digit: " + w1);
        System.out.println("Second Digit: " + d2);
        System.out.println("Weighted Second Digit: " + w2);
        System.out.println("Third Digit: " + d3);
        System.out.println("Weighted Third Digit: " + w3);
        System.out.println("Forth Digit: " + d4);
        System.out.println("Weighted Forth Digit: " + w4);

        int numDecimal = w1 + w2 + w3 + w4;
        System.out.println("\nDecimal Number: " + numDecimal);

    }
}
