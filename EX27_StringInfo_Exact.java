package chapter2;

import java.util.Scanner;

public class EX27_StringInfo_Exact {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        int length = input.length();
        char firstChar = input.charAt(0);
        char lastChar = input.charAt(length - 1);

        // Print each digit of the length on a separate line (to mimic book format)
        String lengthStr = String.valueOf(length);
        for (int i = 0; i < lengthStr.length(); i++) {
            System.out.println(lengthStr.charAt(i));
        }

        System.out.println(firstChar);
        System.out.println(lastChar);

        scanner.close();
    }
}