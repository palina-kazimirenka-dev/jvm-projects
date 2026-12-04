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
        String remaining = asciiString.trim();
        while (!remaining.isEmpty()) {
            int spaceIndex = remaining.indexOf(' ');
            String codeStr;
            if (spaceIndex == -1) {
                codeStr = remaining;
                remaining = "";
            } else {
                codeStr = remaining.substring(0, spaceIndex);
                remaining = remaining.substring(spaceIndex + 1).trim();
            }
            decodedBuilder.append((char) Integer.parseInt(codeStr));
        }

        System.out.println("Decoded text: " + decodedBuilder);
    }
}
