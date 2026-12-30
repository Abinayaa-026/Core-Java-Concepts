package MethodsInJava;

// It is a method declared without a body (implementation), ending with a semicolon instead of curly braces.

// Abstract class
abstract class Animal {

    // Abstract method
    abstract void sound();

    // Normal method
    void display() {

        System.out.println("Animal Information");
    }
}

// Child class
class Dog extends Animal {

    // Implementing abstract method
    @Override
    void sound() {

        System.out.println("Dog barks");
    }
}

public class AbstractMethod {

    public static void main(String[] args) {

        Dog obj = new Dog();

        obj.display();
        obj.sound();
    }
}