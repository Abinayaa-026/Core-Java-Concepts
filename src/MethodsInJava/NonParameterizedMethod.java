package MethodsInJava;

public class NonParameterizedMethod {
	
	// A method that does not accept any parameters.
	
	static void display() {
		
		System.out.println("Welcome to JayaSurya");
	}
	
	static int addition() {
		
		int a = 10;
		int b = 20;
		
		return a + b;
	}

	public static void main(String[] args) {
		
		display();
		
		int result = addition();
		
		System.out.println("Addition: " + result);
	}
}
