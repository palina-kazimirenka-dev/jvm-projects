package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("Enter a number N: ");
            if (scanner.hasNextInt()) {
                int n = scanner.nextInt();
                for (int i = 1; i <= 10; i++) {
                    System.out.println(n + " * " + i + " = " + (n * i));
                }
                break;
            } else {
                scanner.next();
                System.out.println("Error: enter a valid integer.");
            }
        }
    }
}
