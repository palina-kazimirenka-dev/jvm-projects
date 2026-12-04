package org.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        double length = 0;
        while (length <= 0) {
            System.out.print("Enter the length of the rectangle: ");
            if (scanner.hasNextDouble()) {
                length = scanner.nextDouble();
            } else {
                scanner.next();
            }
            if (length <= 0) System.out.println("Error: enter a number greater than 0.");
        }

        double width = 0;
        while (width <= 0) {
            System.out.print("Enter the width of the rectangle: ");
            if (scanner.hasNextDouble()) {
                width = scanner.nextDouble();
            } else {
                scanner.next();
            }
            if (width <= 0) System.out.println("Error: enter a number greater than 0.");
        }

        System.out.println("Perimeter of a rectangle: " + 2 * (length + width));
        System.out.println("Area of a rectangle: " + length * width);
    }
}
