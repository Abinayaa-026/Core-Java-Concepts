package MethodsInJava;

public class StaticMethod {
	// Static methods belong to the class. 
	// They can be called directly from a static context without creating an object.
	
	static int a = 100;
	
	static void display() {
			
			System.out.println("Static Method");
			System.out.println("Value: " + a);
		}
	
	static int square(int number) {
		
		return number * number;
	}

	public static void main(String[] args) {
		
		// Calling static method directly
		display();
		
		int result = square(5);
		
		System.out.println("Square: " + result);
	}
}
