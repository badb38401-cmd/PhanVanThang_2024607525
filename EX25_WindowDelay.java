package chapter2;

import javax.swing.JFrame;

public class EX25_WindowDelay {
    public static void main(String[] args) {
        // Create the frame
        JFrame myWindow = new JFrame("Blinking Frame");

        // Set size and close behavior
        myWindow.setSize(300, 200);
        myWindow.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Make it visible
        myWindow.setVisible(true);

        // Pause for 0.5 seconds (500 milliseconds)
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Hide the window
        myWindow.setVisible(false);

        // Pause again for 0.5 seconds
        try {
            Thread.sleep(500);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Show the window again
        myWindow.setVisible(true);
    }
}