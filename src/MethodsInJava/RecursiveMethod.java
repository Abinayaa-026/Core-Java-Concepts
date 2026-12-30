package MethodsInJava;

public class RecursiveMethod {
	
	// A recursive method calls itself until a stopping condition is reached.
	
	// Recursive method
	static int factorial(int number) {
		
		// Base condition
		if (number == 0 || number == 1) {
			
			return 1;
		}
		
		// Recursive call
		return number * factorial(number - 1);
	}

	public static void main(String[] args) {
		
		int number = 5;
		
		int result = factorial(number);
		
		System.out.println("Number: " + number);
		System.out.println("Factorial: " + result);
	}
}
