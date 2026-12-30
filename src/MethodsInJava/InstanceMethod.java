package MethodsInJava;

public class InstanceMethod {
	// Instance methods belong to objects. 
	// You need to create an object to call them.
	
	int a = 100;
	
	void display() {
		
		System.out.println("Instance Method");
		System.out.println("Value: " + a);
	}
	
	int addition(int x, int y) {
		
		return x + y;
	}

	public static void main(String[] args) {
		
		// Object Creation
		InstanceMethod obj = new InstanceMethod();
		
		// Calling Instance Methods
		obj.display();
		
		int result = obj.addition(10, 20);
		
		System.out.println("Addition: " + result);
	}
}
