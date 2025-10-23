package chapter2;

import javax.swing.JFrame;
import java.util.Scanner;

public class EX22_CustomFrame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Nhập tiêu đề cửa sổ
        System.out.print("Nhập tiêu đề cửa sổ: ");
        String title = scanner.nextLine();

        // Nhập chiều rộng W
        System.out.print("Nhập chiều rộng (pixels): ");
        int width = scanner.nextInt();

        // Nhập chiều cao H
        System.out.print("Nhập chiều cao (pixels): ");
        int height = scanner.nextInt();

        // Tạo frame với kích thước và tiêu đề người dùng nhập
        JFrame frame = new JFrame(title);
        frame.setSize(width, height);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);

        scanner.close();
    }
}