package com.pluralsight;

import java.awt.*;

public abstract class Shape{
   protected Turtle turtle;
    protected Point location;
    protected Color color;
    protected double border;

    public Shape(Turtle turtle, Point location, Color color, double border){
        this.turtle = turtle;
        this.location = location;
        this.color = color;
        this.border = border;
    }

    public Turtle getTurtle() {
        return turtle;
    }

    public Point getLocation() {
        return location;
    }

    public Color getColor() {
        return color;
    }


    public double getBorder() {
        return border;
    }

    public abstract void paint(Turtle turtle);

    public String toString(){
        return getClass().getSimpleName() + "at" +  location.x + "," + location.y + "Color is =" + color + "Border =" + border;
    }

}
