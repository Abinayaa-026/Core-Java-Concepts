package MethodsInJava;

class Parent {

    void display() {

        System.out.println("Parent Class Method");
    }
}

class Child extends Parent {

    @Override
    void display() {

        System.out.println("Child Class Method");
    }
}

public class MethodOverriding {

    public static void main(String[] args) {

        // Parent class reference
        // Child class object
    	// This is called runtime polymorphism.

        Parent obj = new Child();

        obj.display();
    }
}