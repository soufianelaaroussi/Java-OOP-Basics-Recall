package com.basics.oop.inheritance;

/**
 * Cat class - Another derived class demonstrating inheritance
 */
public class Cat extends Animal {
    private String furColor;
    
    public Cat(String name, int age, String furColor) {
        super(name, age);
        this.furColor = furColor;
    }
    
    // Method Overriding
    @Override
    public void makeSound() {
        System.out.println(name + " says: Meow! Meow!");
    }
    
    // Cat-specific method
    public void scratch() {
        System.out.println(name + " is scratching the furniture");
    }
    
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Fur Color: " + furColor);
    }
    
    public String getFurColor() {
        return furColor;
    }
}
