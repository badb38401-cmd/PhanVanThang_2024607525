package chapter2;

import java.util.Scanner;

public class EX28_MiddleCharacter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input a word
        System.out.print("Enter a word with an odd number of characters: ");
        String word = scanner.nextLine();

        // Find the middle index (integer division gives only the quotient)
        int middleIndex = word.length() / 2;

        // Get the middle character
        char middleChar = word.charAt(middleIndex);

        // Output result
        System.out.println("The middle character is: " + middleChar);

        scanner.close();
    }
}