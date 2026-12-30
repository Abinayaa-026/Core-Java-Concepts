package com.java.basics;

public class DecisionMaking {
	
	public static void main(String[] args) {
		
		// 1. SIMPLE IF STATEMENT
		System.out.println("=== SIMPLE IF ===");
		
		int age = 20;
		
		if (age >= 18) {
			System.out.println("Eligible to vote");
		}
		
		// 2. IF-ELSE STATEMENT
		System.out.println("\n=== IF-ELSE ===");
		
		int number = 7;
		
		if (number % 2 == 0) {
			System.out.println("Even Number");
		} else {
			System.out.println("Odd Number");
		}
		
		// 3. ELSE-IF LADDER
		System.out.println("\n=== ELSE-IF LADDER ===");
		
		int mark = 85;
		
		if (mark >= 90) {
			System.out.println("Grade A");
		} else if (mark >= 80) {
			System.out.println("Grade B");
		} else if (mark >= 70) {
			System.out.println("Grade C");
		} else if (mark >= 50) {
			System.out.println("Grade D");
		} else {
			System.out.println("Fail");
		}
		
		// 4. NESTED IF STATEMENT
		System.out.println("\n=== NESTED IF ===");
		
		int studentAge = 22;
		boolean hasID = true;
		
		if (studentAge >= 18) {
			
			if (hasID) {
				System.out.println("Entry Allowed");
			} else {
				System.out.println("ID Required");
			}
		} else {
			System.out.println("Entry Not Allowed");
		}
		
		// 5. SWITCH STATEMENT
        System.out.println("\n=== SWITCH STATEMENT ===");

        int day = 3;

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

            case 4:
                System.out.println("Thursday");
                break;

            case 5:
                System.out.println("Friday");
                break;

            case 6:
                System.out.println("Saturday");
                break;

            case 7:
                System.out.println("Sunday");
                break;

            default:
                System.out.println("Invalid Day");
        }


        System.out.println("\n=== ALL DECISION STATEMENTS COMPLETED ===");
	}

}
