package com.basics.oop.abstraction;

/**
 * Circle class extending abstract Shape class
 * Must implement all abstract methods from Shape
 */
public class Circle extends Shape {
    private double radius;
    
    public Circle(double radius) {
        super("Red");  // Default color
        this.radius = radius;
    }
    
    public Circle(double radius, String color) {
        super(color);
        this.radius = radius;
    }
    
    // Implementing abstract method
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    // Implementing abstract method
    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
    
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        }
    }
}
