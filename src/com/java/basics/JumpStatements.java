package com.java.basics;

public class JumpStatements {
	
	 public static void main(String[] args) {

	        // 1. BREAK STATEMENT
	        System.out.println("1. Break Statement");

	        for (int i = 1; i <= 10; i++) {

	            if (i == 5) {
	                break;
	            }

	            System.out.println(i);
	        }


	        // 2. CONTINUE STATEMENT
	        System.out.println("\n2. Continue Statement");

	        for (int i = 1; i <= 10; i++) {

	            if (i == 5) {
	                continue;
	            }

	            System.out.println(i);
	        }


	        // 3. RETURN STATEMENT
	        System.out.println("\n3. Return Statement");

	        display();


	        // 4. BREAK IN NESTED LOOP
	        System.out.println("\n4. Break in Nested Loop");

	        for (int i = 1; i <= 3; i++) {

	            for (int j = 1; j <= 3; j++) {

	                if (j == 2) {
	                    break;
	                }

	                System.out.println(i + " " + j);
	            }
	        }


	        // 5. CONTINUE IN NESTED LOOP
	        System.out.println("\n5. Continue in Nested Loop");

	        for (int i = 1; i <= 3; i++) {

	            for (int j = 1; j <= 3; j++) {

	                if (j == 2) {
	                    continue;
	                }

	                System.out.println(i + " " + j);
	            }
	        }


	        // 6. BREAK IN SWITCH
	        System.out.println("\n6. Break in Switch");

	        int day = 2;

	        switch (day) {

	            case 1:
	                System.out.println("Monday");
	                break;

	            case 2:
	                System.out.println("Tuesday");
	                break;

	            case 3:
	                System.out.println("Wednesday");
	                break;

	            default:
	                System.out.println("Invalid Day");
	        }


	        // 7. RETURN WITH VALUE
	        System.out.println("\n7. Return With Value");

	        int result = add(10, 20);

	        System.out.println("Sum = " + result);
	    }


	    // Method using return without value
	    static void display() {

	        System.out.println("Welcome to Java");

	        return;
	    }


	    // Method using return with value
	    static int add(int a, int b) {

	        return a + b;
	    }

}
