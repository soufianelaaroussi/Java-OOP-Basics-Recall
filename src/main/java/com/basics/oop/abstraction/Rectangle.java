package com.basics.oop.abstraction;

/**
 * Rectangle class extending abstract Shape class
 */
public class Rectangle extends Shape {
    private double length;
    private double width;
    
    public Rectangle(double length, double width) {
        super("Blue");  // Default color
        this.length = length;
        this.width = width;
    }
    
    public Rectangle(double length, double width, String color) {
        super(color);
        this.length = length;
        this.width = width;
    }
    
    // Implementing abstract method
    @Override
    public double calculateArea() {
        return length * width;
    }
    
    // Implementing abstract method
    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
    
    public double getLength() {
        return length;
    }
    
    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        }
    }
    
    public double getWidth() {
        return width;
    }
    
    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        }
    }
}
