package chapter2;

import java.util.Scanner;

public class EX19_FullNameFormatter {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập first, middle, last name
        System.out.print("Nhap First name: ");
        String firstName = scanner.nextLine();

        System.out.print("Nhap Middle name: ");
        String middleName = scanner.nextLine();

        System.out.print("Nhap Last name: ");
        String lastName = scanner.nextLine();

        // Lấy chữ cái đầu của middle name và thêm dấu chấm
        String middleInitial = middleName.charAt(0) + ".";

        // Kết quả: FirstName M. LastName
        String fullName = firstName + " " + middleInitial + " " + lastName;

        // Xuất ra màn hình console
        System.out.println("Ket qua: " + fullName);

        scanner.close();
    }
}