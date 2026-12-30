package MethodsInJava;

class ParentClass {
	
	// A final method is a locked method in a parent class that subclass can inherit and use, but cannot override.
	
	final void display() {
		
		System.out.println("This is Final Method");
	}
	
	void show() {
		
		System.out.println("Parent Show Method");
	}
}

class ChildClass extends ParentClass {
	
	// Normal method overriding
	@Override
	void show() {
		
		System.out.println("Child Show Method");
	}
	
	// Cannot override final display() method
	
}

public class FinalMethod {

	public static void main(String[] args) {
		
		ChildClass obj = new ChildClass();
		
		obj.display();
		obj.show();
	}
}
