package MethodsInJava;

// A method that allows only one thread to access and execute it at a time on a single object.

class Counter {
	
	int count = 0;
	
	// Synchronized method
	synchronized void increment() {
		
		count++;
	}
}

public class SynchronizedMethod {

	public static void main(String[] args) throws InterruptedException {
		
		Counter obj = new Counter();
		
		// First thread
		Thread t1 = new Thread(() -> {
			
			for (int i = 1; i <= 1000; i++) {
				
				obj.increment();
			}
		});
		
		// Second thread
		Thread t2 = new Thread(() -> {
			
			for (int i = 1; i <= 1000; i++) {
				
				obj.increment();
			}
		});
		
		// Starting threads
		t1.start();
		t2.start();
		
		// Waiting for both threads 
		t1.join();
		t2.join();
		
		System.out.println("Final Count: " + obj.count);
	}
}
