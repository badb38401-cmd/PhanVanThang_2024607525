package chapter2;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EX20_TodayDate {
    public static void main(String[] args) {
        // Lấy ngày hiện tại
        LocalDate today = LocalDate.now();

        // Định dạng: d MMMM yyyy
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy");

        // In ra màn hình console
        System.out.println("Hom nay la: " + today.format(formatter));
    }
}