package MethodsInJava;

public class MethodOverloading {
	
	// Same method name - different parameters
	// This is called compile-time polymorphism.
	
	static int addition(int a, int b) {
		
		return a + b;
	}
	
	static int addition(int a, int b, int c) {
		
		return a + b + c;
	}
	
	static double addition(double a, double b) {
		
		return a + b;
	}
	
	static void addition(String a, String b) {
		
		System.out.println(a + " " + b);
	}

	public static void main(String[] args) {
		
		System.out.println("Two Numbers: " + addition(10, 20));
		
		System.out.println("Three Numbers: " + addition(10, 20, 30));
		
		System.out.println("Decimal Numbers: " + addition(10.5, 20.5));
		
		addition("Surya", "abi");
	}
}
