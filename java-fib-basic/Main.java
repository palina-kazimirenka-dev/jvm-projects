package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter position N (N >= 1): ");
        int n = scanner.hasNextInt() ? scanner.nextInt() : 0;

        if (n < 1) {
            System.out.println("Error: enter an integer greater than or equal to 1.");
            return;
        }

        long a = 0;
        long b = 1;
        for (int i = 1; i < n; i++) {
            long next = a + b;
            a = b;
            b = next;
        }

        System.out.println("Fibonacci number #" + n + " is: " + a);
    }
}
