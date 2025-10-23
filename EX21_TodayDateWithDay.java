package chapter2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EX21_TodayDateWithDay {
    public static void main(String[] args) {
        // Lấy ngày hiện tại
        LocalDate today = LocalDate.now();

        // Định dạng: EEEE MMMM d, yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("EEEE MMMM d, yyyy");

        // In ra man hình console
        System.out.println("Hom nay la: " + today.format(formatter));
    }
}