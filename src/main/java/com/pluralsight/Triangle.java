package com.pluralsight;

import java.awt.*;
//com.pluralsight.Triangle class
public class Triangle extends Shape {
    private double sideLength;

    public Triangle(Turtle turtle,Point location, Color color, double border,double sideLength) {
        super(turtle, location, color, border);
        this.sideLength = sideLength;
    }

    @Override
    public void paint(Turtle turtle){
        turtle.penUp();
        turtle.goTo(getLocation().x, getLocation().y);
        turtle.penDown();
        turtle.setColor(color);
        turtle.setPenWidth(border);


        for(int i = 0 ; i < 3 ; i++){
            turtle.forward(sideLength);
            turtle.turnRight(120);
        }

    }
}
