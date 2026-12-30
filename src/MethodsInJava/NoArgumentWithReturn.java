package MethodsInJava;

public class NoArgumentWithReturn {
	
	static int addition() {
		
		int a = 10;
		int b = 20;
		
		int result = a + b;
		
		return result;
	}
	
	static String display() {
		
		return "Welcome to JayaSurya";
	}

	public static void main(String[] args) {
		
		// int datatype
		int sum = addition();
		
		// String datatype
		String message = display();
		
		System.out.println("Addition: " + sum);
		System.out.println("Message: " + message);
	}
}
