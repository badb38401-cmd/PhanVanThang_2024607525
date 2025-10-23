package chapter2;

import javax.swing.JFrame;

public class EX24_PositionedFrame {
    public static void main(String[] args) {
        // Create a new frame
        JFrame frame = new JFrame("My First Frame");

        // Set the size of the frame (width = 300, height = 200)
        frame.setSize(300, 200);

        // Set the location: x = 100 (from left), y = 50 (from top)
        frame.setLocation(100, 50);

        // Exit the application when the user closes the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make the frame visible
        frame.setVisible(true);
    }
}
