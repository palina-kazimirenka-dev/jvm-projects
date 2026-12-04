package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a phrase: ");
        String remaining = scanner.nextLine().trim();
        StringBuilder result = new StringBuilder();

        while (!remaining.isEmpty()) {
            int lastSpaceIndex = remaining.lastIndexOf(' ');
            if (lastSpaceIndex == -1) {
                result.append(remaining);
                break;
            } else {
                String word = remaining.substring(lastSpaceIndex + 1);
                result.append(word).append(" ");
                remaining = remaining.substring(0, lastSpaceIndex).trim();
            }
        }

        System.out.println("Result: " + result);
    }
}
