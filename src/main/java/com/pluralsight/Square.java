package com.pluralsight;

import java.awt.*;
//com.pluralsight.Square class
public class Square extends Shape {
    private double side;

    public Square(Turtle turtle, Point location, Color color, double border, double side) {
        super(turtle, location, color, border);
        this.side = side;
    }

    @Override
    public void paint(Turtle turtle) {
    }
}
