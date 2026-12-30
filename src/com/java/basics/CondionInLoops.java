package com.java.basics;

public class CondionInLoops {
	
	 public static void main(String[] args) {

	        // 1. FOR LOOP
	        System.out.println("=== FOR LOOP ===");

	        for(int i = 1; i <= 5; i++) {
	            System.out.println(i);
	        }


	        // 2. WHILE LOOP
	        System.out.println("\n=== WHILE LOOP ===");

	        int a = 1;

	        while(a <= 5) {
	            System.out.println(a);
	            a++;
	        }


	        // 3. DO-WHILE LOOP
	        System.out.println("\n=== DO-WHILE LOOP ===");

	        int b = 1;

	        do {
	            System.out.println(b);
	            b++;
	        }
	        while(b <= 5);


	        // 4. ENHANCED FOR LOOP
	        System.out.println("\n=== ENHANCED FOR LOOP ===");

	        int numbers[] = {10, 20, 30, 40, 50};

	        for(int num : numbers) {
	            System.out.println(num);
	        }


	        System.out.println("\n=== ALL LOOPS COMPLETED ===");
	    }

}
