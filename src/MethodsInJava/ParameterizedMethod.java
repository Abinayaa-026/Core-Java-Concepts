package MethodsInJava;

public class ParameterizedMethod {
	
	// A method accepts one or more parameters during method declaration.
	
	// Parameterized method
			static void display(String name, int age) {
				
				System.out.println("Name: " + name);
				System.out.println("Age: " + age);
			}
			
			static int addition(int a, int b) {
				
				return a + b;
			}

	public static void main(String[] args) {
		
		display("Surya", 37);
		
		int result = addition(10, 20);
		
		System.out.println("Addition: " + result);
	}
}
