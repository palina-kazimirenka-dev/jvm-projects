package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a phrase: ");
        String remaining = scanner.nextLine().trim();
        StringBuffer result = new StringBuffer();

        while (!remaining.isEmpty()) {
            int spaceIndex = remaining.indexOf(' ');
            if (spaceIndex == -1) {
                result.insert(0, remaining);
                break;
            } else {
                String word = remaining.substring(0, spaceIndex);
                result.insert(0, " " + word);
                remaining = remaining.substring(spaceIndex + 1).trim();
            }
        }

        System.out.println("Result: " + result);
    }
}
