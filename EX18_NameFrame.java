package chapter2;

import javax.swing.JFrame;
import java.util.Scanner;

public class EX18_NameFrame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập tên (first name) và họ (last name)
        System.out.print("Nhap ten (First name): ");
        String firstName = scanner.nextLine();

        System.out.print("Nhap ho (Last name): ");
        String lastName = scanner.nextLine();

        // Ghép thành dạng "Last, First"
        String title = lastName + ", " + firstName;

        // Tạo frame với tiêu đề là "Last, First"
        JFrame frame = new JFrame(title);

        // Đặt kích thước cửa sổ
        frame.setSize(800, 600);

        // Đóng chương trình khi nhấn nút X
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Hiển thị cửa sổ
        frame.setVisible(true);

        scanner.close();
    }
}