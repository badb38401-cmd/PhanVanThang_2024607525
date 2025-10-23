package chapter2;

import java.util.Scanner;

public class EX26_SplitExclamation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string containing one exclamation mark
        System.out.print("Enter a string that contains one exclamation mark (!): ");
        String input = scanner.nextLine();

        // Find position of '!'
        int index = input.indexOf('!');

        // Split into two parts
        String before = input.substring(0, index).trim();
        String after = input.substring(index + 1).trim();

        // Output results
        System.out.println("Before: " + before);
        System.out.println("After: " + after);

        // Optionally print the combined version without '!'
        System.out.println("Combined: " + before + " " + after);

        scanner.close();
    }
}