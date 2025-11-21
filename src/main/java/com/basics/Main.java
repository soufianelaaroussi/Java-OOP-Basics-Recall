package com.basics;

import com.basics.oop.encapsulation.BankAccount;
import com.basics.oop.inheritance.Dog;
import com.basics.oop.inheritance.Cat;
import com.basics.oop.polymorphism.Calculator;
import com.basics.oop.abstraction.Circle;
import com.basics.oop.abstraction.Rectangle;

/**
 * Main class demonstrating various OOP concepts in Java
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Java OOP Basics Demo ===\n");
        
        // 1. Encapsulation Example
        demonstrateEncapsulation();
        
        // 2. Inheritance Example
        demonstrateInheritance();
        
        // 3. Polymorphism Example
        demonstratePolymorphism();
        
        // 4. Abstraction Example
        demonstrateAbstraction();
    }
    
    private static void demonstrateEncapsulation() {
        System.out.println("1. ENCAPSULATION");
        System.out.println("----------------");
        
        BankAccount account = new BankAccount("12345", "John Doe", 1000.0);
        System.out.println("Account created: " + account.getAccountHolder());
        System.out.println("Initial balance: $" + account.getBalance());
        
        account.deposit(500.0);
        System.out.println("After deposit: $" + account.getBalance());
        
        account.withdraw(200.0);
        System.out.println("After withdrawal: $" + account.getBalance());
        
        account.withdraw(2000.0); // This should fail
        System.out.println();
    }
    
    private static void demonstrateInheritance() {
        System.out.println("2. INHERITANCE");
        System.out.println("----------------");
        
        Dog dog = new Dog("Buddy", 3, "Golden Retriever");
        dog.makeSound();
        dog.eat();
        dog.fetch();
        
        System.out.println();
        
        Cat cat = new Cat("Whiskers", 2, "Persian");
        cat.makeSound();
        cat.eat();
        cat.scratch();
        
        System.out.println();
    }
    
    private static void demonstratePolymorphism() {
        System.out.println("3. POLYMORPHISM");
        System.out.println("----------------");
        
        Calculator calc = new Calculator();
        
        // Method Overloading (Compile-time polymorphism)
        System.out.println("5 + 3 = " + calc.add(5, 3));
        System.out.println("5.5 + 3.2 = " + calc.add(5.5, 3.2));
        System.out.println("1 + 2 + 3 = " + calc.add(1, 2, 3));
        
        System.out.println();
    }
    
    private static void demonstrateAbstraction() {
        System.out.println("4. ABSTRACTION");
        System.out.println("----------------");
        
        Circle circle = new Circle(5.0);
        System.out.println("Circle with radius 5:");
        System.out.println("Area: " + circle.calculateArea());
        System.out.println("Perimeter: " + circle.calculatePerimeter());
        circle.displayInfo();
        
        System.out.println();
        
        Rectangle rectangle = new Rectangle(4.0, 6.0);
        System.out.println("Rectangle 4x6:");
        System.out.println("Area: " + rectangle.calculateArea());
        System.out.println("Perimeter: " + rectangle.calculatePerimeter());
        rectangle.displayInfo();
        
        System.out.println();
    }
}
