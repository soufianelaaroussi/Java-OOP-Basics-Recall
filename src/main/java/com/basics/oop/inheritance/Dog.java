package com.basics.oop.inheritance;

/**
 * Dog class - Derived class (Child/Subclass)
 * Demonstrates inheritance by extending Animal
 */
public class Dog extends Animal {
    private String breed;
    
    // Constructor using super() to call parent constructor
    public Dog(String name, int age, String breed) {
        super(name, age);  // Call parent constructor
        this.breed = breed;
    }
    
    // Method Overriding - providing specific implementation
    @Override
    public void makeSound() {
        System.out.println(name + " says: Woof! Woof!");
    }
    
    // Dog-specific method
    public void fetch() {
        System.out.println(name + " is fetching the ball");
    }
    
    // Overriding displayInfo with additional information
    @Override
    public void displayInfo() {
        super.displayInfo();  // Call parent method
        System.out.println("Breed: " + breed);
    }
    
    public String getBreed() {
        return breed;
    }
}
