package MethodsInJava;

public class ArgumentWithReturn {
	
	static int addition(int a, int b) {
		
		return a + b;
	}
	
	static int multiplication(int a, int b) {
		
		return a * b;
	}
	
	static double division(double a, double b) {
		
		return a / b;
	}

	public static void main(String[] args) {
		
		int sum = addition(10, 20);
		
		int product = multiplication(5, 4);
		
		double result = division(20.0, 4.0);
		
		System.out.println("Addition: " + sum);
		System.out.println("multiplication: " + product);
		System.out.println("Division: " + result);
	}
}
