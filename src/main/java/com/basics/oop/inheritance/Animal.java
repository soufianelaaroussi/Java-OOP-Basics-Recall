package com.basics.oop.inheritance;

/**
 * Animal - Base class (Parent/Superclass)
 * 
 * Inheritance: Mechanism where a new class inherits properties and behaviors
 * from an existing class.
 */
public class Animal {
    // Protected fields - accessible to subclasses
    protected String name;
    protected int age;
    
    // Constructor
    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }
    
    // Method that can be inherited
    public void eat() {
        System.out.println(name + " is eating");
    }
    
    // Method that can be overridden
    public void makeSound() {
        System.out.println("The animal makes a sound");
    }
    
    // Getters
    public String getName() {
        return name;
    }
    
    public int getAge() {
        return age;
    }
    
    // Method to display info
    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}
