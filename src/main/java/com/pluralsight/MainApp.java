package com.pluralsight;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class MainApp
{
    private static Turtle turtle;
    private static World world;
    private static List<Shape> shape = new ArrayList<>();


    public static void main(String[] args)
    {

        Scanner sc = new Scanner(System.in);
        // This starter code to get you familiar with how
        // the TurtleLogo application works

        // The world is your canvas
        World world = new World(200, 200);
        Turtle turtle = new Turtle(world,-100, -100);

        
        int width = 200;
        int height = 200;

        // calculate the hypotenuse (diagonal)
        // a2 + b2 = c2
        double widthSquared = Math.pow(width, 2);
        double heightSquared = Math.pow(height, 2);
        double hypotenuse = Math.sqrt(widthSquared + heightSquared);


        turtle.setPenWidth(3);
        turtle.setColor(Color.GREEN);

        turtle.turnRight(45);
        turtle.forward(hypotenuse);

        turtle.penUp();
        turtle.goTo(100, 100);
        turtle.turnRight(90);

        turtle.penDown();
        turtle.forward(hypotenuse);

        boolean run = true;
        while(run)
        {
            System.out.println("====Home Screen====");
            System.out.println("1) Add com.pluralsight.Shape");
            System.out.println("2) Save Image");
            System.out.println("3) Exit");
            System.out.print("Choose an option(1-3): ");
            int choice = sc.nextInt();

            switch(choice){
                case 1:
                    addShape(sc);
                case 2:
                    break;
                case 3:
                    System.out.println("==Bye Bye==");
                    run = false;
                default:
                    System.out.println("\nInvalid choice\n");
            }
        }
    }

    private static void addShape(Scanner sc){
        System.out.println("\n====Pick A com.pluralsight.Shape===\n");
        System.out.println("1) com.pluralsight.Square");
        System.out.println("2) com.pluralsight.Triangle");
        System.out.println("3) com.pluralsight.Circle");
        System.out.print("Choose an option(1-3): ");
        int choice = sc.nextInt();

        System.out.print("\nBorder Width: ");
        double border = sc.nextDouble();

        System.out.println("===Border Color you want===");
        System.out.print("Pick a number(0-255): ");
        int r = sc.nextInt();
        System.out.print("Pick a number(0-255): ");
        int g = sc.nextInt();
        System.out.print("Pick a number(0-255): ");
        int b = sc.nextInt();
        Color color = new Color(r,g,b);

        System.out.println("==Location Of com.pluralsight.Shape==");
        System.out.print("Enter X Coordinates: ");
        int x = sc.nextInt();
        System.out.print("Enter Y Coordinates: ");
        int y = sc.nextInt();
        Point location = new Point(x, y);

        Shape shape = null;

        switch(choice){
            case 1:
                System.out.println("What is the Side Length: ");
                int sideLength = sc.nextInt();
                shape = new Square(turtle,location,color,border,sideLength);

            case 2:
                System.out.println("What is the Side Length: ");
                int side =  sc.nextInt();
                shape = new Triangle(turtle,location,color,border,side);
                break;
            case 3:
                System.out.print("\nWhat is the radius?: ");
                double radius = sc.nextDouble();
                shape = new Circle(turtle,location, color, border, radius);
            default:
                System.out.println("\nInvalid choice\n");

        }

    }

}
