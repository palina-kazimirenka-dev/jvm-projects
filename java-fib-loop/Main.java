package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = 0;
        while (n < 1) {
            System.out.print("Enter position N (N >= 1): ");
            n = scanner.hasNextInt() ? scanner.nextInt() : 0;
            if (n == 0) scanner.next();
            if (n < 1) System.out.println("Error: enter an integer greater than or equal to 1.");
        }

        long a = 0, b = 1;
        for (int i = 1; i < n; i++) {
            b += a;
            a = b - a;
        }

        System.out.println("Fibonacci number #" + n + " is: " + a);
    }
}
