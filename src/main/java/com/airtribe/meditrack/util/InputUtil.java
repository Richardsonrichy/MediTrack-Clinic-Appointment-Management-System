package com.airtribe.meditrack.util;

import java.util.Scanner;

public class InputUtil {

    private InputUtil() {}

    // ---------- INTEGER INPUT ----------
    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            if (input.matches("\\d+")) {
                return Integer.parseInt(input);
            }

            System.out.println("❌ Invalid input. Please enter a number.");
        }
    }

    // ---------- DOUBLE INPUT ----------
    public static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine();

            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("❌ Invalid input. Please enter a valid decimal number.");
            }
        }
    }

    // ---------- STRING INPUT ----------
    public static String readString(Scanner scanner, String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }
}

