package com.java.basics;

interface Animal {
	void sound();
}

class Dog implements Animal {
	public void sound() {
		System.out.println("Dog barks");
	}
}

class Student {
	String name = "Abinaya";
	int age = 22;
}

public class NonPrimitiveDataTypes {
	
	public static void main(String[] args) {
		
		// 1. String
		String course = "Java Full Stack";
		System.out.println("String: " + course);
		
		// 2. Array
		int[] marks = {80, 85, 90, 95};
		
		System.out.println("\nArray Elements");
		for (int mark : marks) {
			System.out.println(mark);
		}
		
		// 3. Class and Object
		Student s1 = new Student();
		
		System.out.println("\nClass and Objects:");
		System.out.println("Name: " + s1.name);
		System.out.println("Age: " + s1.age);
		
		// 4. Interface
		Dog d = new Dog();
		
		System.out.println("\nInterface:");
		d.sound();
	}
}
