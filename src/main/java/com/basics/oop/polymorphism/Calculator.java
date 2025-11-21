package com.basics.oop.polymorphism;

/**
 * Calculator class demonstrating Polymorphism
 * 
 * Polymorphism: The ability of objects to take on different forms.
 * - Method Overloading (Compile-time polymorphism)
 * - Method Overriding (Runtime polymorphism)
 */
public class Calculator {
    
    // Method Overloading - Same method name, different parameters
    
    // Add two integers
    public int add(int a, int b) {
        System.out.println("Adding two integers");
        return a + b;
    }
    
    // Add three integers
    public int add(int a, int b, int c) {
        System.out.println("Adding three integers");
        return a + b + c;
    }
    
    // Add two doubles
    public double add(double a, double b) {
        System.out.println("Adding two doubles");
        return a + b;
    }
    
    // Multiply methods demonstrating overloading
    public int multiply(int a, int b) {
        return a * b;
    }
    
    public double multiply(double a, double b) {
        return a * b;
    }
    
    // Different number and types of parameters
    public double calculateArea(double radius) {
        System.out.println("Calculating circle area");
        return Math.PI * radius * radius;
    }
    
    public double calculateArea(double length, double width) {
        System.out.println("Calculating rectangle area");
        return length * width;
    }
    
    public double calculateArea(double base, double height, boolean isTriangle) {
        System.out.println("Calculating triangle area");
        return 0.5 * base * height;
    }
}
