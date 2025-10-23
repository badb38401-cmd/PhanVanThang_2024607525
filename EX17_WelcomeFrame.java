package chapter2;

import javax.swing.JFrame;

public class EX17_WelcomeFrame {
    public static void main(String[] args) {
        // Create a frame
        JFrame frame = new JFrame("Welcome to Java");

        // Set size: width 800, height 600
        frame.setSize(800, 600);

        // Close the program when the user closes the window
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make the frame visible
        frame.setVisible(true);
    }
}