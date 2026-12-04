package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int score = -1;
        while (score < 0 || score > 100) {
            System.out.print("Enter student score (0-100): ");
            score = scanner.hasNextInt() ? scanner.nextInt() : -1;
            if (score == -1) scanner.next();
            if (score < 0 || score > 100) System.out.println("Error: enter an integer from 0 to 100.");
        }

        String grade;
        if (score >= 90) {
            grade = "A";
        } else if (score >= 75) {
            grade = "B";
        } else if (score >= 50) {
            grade = "C";
        } else if (score >= 30) {
            grade = "D";
        } else {
            grade = "F";
        }

        System.out.println("Grade: " + grade);
    }
}
