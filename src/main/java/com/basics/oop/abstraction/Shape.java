package com.basics.oop.abstraction;

/**
 * Abstract class Shape demonstrating Abstraction
 * 
 * Abstraction: Hiding complex implementation details and showing only
 * the necessary features of an object.
 * 
 * Abstract classes cannot be instantiated and may contain abstract methods
 * (methods without implementation) that must be implemented by subclasses.
 */
public abstract class Shape {
    protected String color;
    
    // Constructor
    public Shape() {
        this.color = "Unknown";
    }
    
    public Shape(String color) {
        this.color = color;
    }
    
    // Abstract methods - must be implemented by subclasses
    public abstract double calculateArea();
    public abstract double calculatePerimeter();
    
    // Concrete method - has implementation
    public void displayInfo() {
        System.out.println("This is a " + color + " shape");
        System.out.println("Type: " + this.getClass().getSimpleName());
    }
    
    // Getter and setter
    public String getColor() {
        return color;
    }
    
    public void setColor(String color) {
        this.color = color;
    }
}
