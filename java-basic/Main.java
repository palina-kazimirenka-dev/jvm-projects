package org.example;

import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Enter the length of the rectangle: ");
        double length = scanner.hasNextDouble() ? scanner.nextDouble() : 0.0;
        if (length <= 0) {
            System.out.println("Error: length must be greater than 0.");
            return;
        }

        System.out.print("Enter the width of the rectangle: ");
        double width = scanner.hasNextDouble() ? scanner.nextDouble() : 0.0;
        if (width <= 0) {
            System.out.println("Error: width must be greater than 0.");
            return;
        }

        double perimeter = 2 * (length + width);
        double area = length * width;

        System.out.println("Perimeter of a rectangle: " + perimeter);
        System.out.println("Area of a rectangle: " + area);
    }
}
