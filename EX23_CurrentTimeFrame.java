package chapter2;

import javax.swing.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class EX23_CurrentTimeFrame {
    public static void main(String[] args) {
        // Create a date formatter for the desired time format
        SimpleDateFormat timeFormat = new SimpleDateFormat("hh:mm:ss a");

        // Get the current time
        String currentTime = timeFormat.format(new Date());

        // Create a frame with the current time as title
        JFrame frame = new JFrame(currentTime);
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}