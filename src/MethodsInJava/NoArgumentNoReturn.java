package MethodsInJava;

public class NoArgumentNoReturn {
	
	// No arguments - No Return Value
	static void addition() {
		
		int a = 10;
		int b = 20;
		
		int result = a + b;
		
		System.out.println("Addition: " + result);
	}
	
	static void subraction() {
		
		int a = 50;
		int b = 20;
		
		int result = a - b;
		
		System.out.println("Subraction: " + result);
	}

	public static void main(String[] args) {
		
		addition();
		subraction();

	}
}
