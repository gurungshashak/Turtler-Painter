package com.pluralsight;

import java.awt.*;
//com.pluralsight.Circle class
public class Circle extends Shape {
    private double radius;

    public Circle(Turtle turtle, Point location, Color color, double border, double radius) {
        super(turtle,location, color, border);
        this.radius = radius;
    }


    @Override
    public void paint(Turtle turtle) {
    }
}
