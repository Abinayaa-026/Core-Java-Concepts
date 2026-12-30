package MethodsInJava;

public class ArgumentNoReturn {
	
	// int a, int b - Parameters
	// 10, 20 - Arguments
	
	static void addition(int a, int b) {
		
		int result = a + b;
		
		System.out.println("Addition: " + result);
	}
	
	static void multiplication(int a, int b) {
		
		int result = a * b;
		
		System.out.println("Multiplication: " + result);
	}

	public static void main(String[] args) {
		
		addition(10, 20);
		multiplication(5, 4);
	}
}
