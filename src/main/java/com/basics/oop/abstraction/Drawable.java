package com.basics.oop.abstraction;

/**
 * Interface demonstrating abstraction through interfaces
 * 
 * Interfaces define a contract that classes must follow.
 * All methods in an interface are implicitly abstract and public.
 */
public interface Drawable {
    // Abstract method (implicitly public and abstract)
    void draw();
    
    // Another abstract method
    void resize(double scale);
    
    // Default method (Java 8+) - provides default implementation
    default void display() {
        System.out.println("Displaying the drawable object");
    }
    
    // Static method (Java 8+)
    static void printInfo() {
        System.out.println("This is a Drawable interface");
    }
}
