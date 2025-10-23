package chapter2;

import galapagos.*;

public class EX29_Triangle {
    public static void main(String[] args) {
        // Create a new Turtle
        Turtle turtle = new Turtle();

        // Set the pen color (for example, blue)
        turtle.penColor(Color.BLUE);

        // Set the pen thickness (for example, 3 pixels)
        turtle.penSize(3);

        // Draw an equilateral triangle (each internal angle = 60°, turn = 120°)
        turtle.move(100);
        turtle.turn(120);
        turtle.move(100);
        turtle.turn(120);
        turtle.move(100);
        turtle.turn(120);

        // Keep the window open
        turtle.hide(); // Optional: hides the turtle icon after drawing
    }
}