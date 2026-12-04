package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = scanner.nextLine();

        StringBuilder codesBuilder = new StringBuilder();
        for (int i = 0; i < text.length(); i++) {
            codesBuilder.append((int) text.charAt(i));
            if (i < text.length() - 1) codesBuilder.append(" ");
        }
        String asciiString = codesBuilder.toString();
        System.out.println("ASCII codes: " + asciiString);

        StringBuilder decodedBuilder = new StringBuilder();
        String currentNumber = "";
        for (int i = 0; i < asciiString.length(); i++) {
            char ch = asciiString.charAt(i);
            if (ch != ' ') {
                currentNumber += ch;
            } else if (!currentNumber.isEmpty()) {
                decodedBuilder.append((char) Integer.parseInt(currentNumber));
                currentNumber = "";
            }
        }
        if (!currentNumber.isEmpty()) {
            decodedBuilder.append((char) Integer.parseInt(currentNumber));
        }

        System.out.println("Decoded text: " + decodedBuilder);
    }
}
