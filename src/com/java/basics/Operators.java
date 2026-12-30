package com.java.basics;

public class Operators {
	
	public static void main(String[] args) {
		
		int a = 10;
		int b = 5;
		
		// 1. ARITHMETIC OPERATORS
		System.out.println("=== ARITHMETIC OPERATORS ===");
		System.out.println("Addition: " + (a + b));
		System.out.println("Subraction: " + (a - b));
		System.out.println("Multiplication: " + (a * b));
		System.out.println("Division: " + (a / b));
		System.out.println("Modulus: " + (a % b));
		
		// 2. RELATIONAL OPERATORS
		System.out.println("\n=== RELATIONAL OPERATORS ===");
		System.out.println("Equal: " + (a == b));
		System.out.println("Not Equal: " + (a != b));
		System.out.println("Greater Than: " + (a > b));
		System.out.println("Less Than: " + (a < b));
		System.out.println("Greater or Equal: " + (a >= b));
		System.out.println("Less or Equal: " + (a <= b));
		
		// 3. LOGICAL OPERATORS
		System.out.println("\n=== LOGICAL OPERATORS ===");
		System.out.println("AND: " + (a > 5 && b > 10));
		System.out.println("OR: " + (a > 5 || b < 10));
		System.out.println("NOT: " + !(a > b));
		
		// 4. ASSIGNMENT OPERATORS
        System.out.println("\n=== ASSIGNMENT OPERATORS ===");

        int x = 10;

        System.out.println("Initial: " + x);

        x += 5;
        System.out.println("Addition Assignment: " + x);

        x -= 3;
        System.out.println("Subtraction Assignment: " + x);

        x *= 2;
        System.out.println("Multiplication Assignment: " + x);

        x /= 4;
        System.out.println("Division Assignment: " + x);

        x %= 3;
        System.out.println("Modulus Assignment: " + x);


        // 5. UNARY OPERATORS
        System.out.println("\n=== UNARY OPERATORS ===");

        int n = 10;

        System.out.println("Unary Plus: " + (+n));
        System.out.println("Unary Minus: " + (-n));
        System.out.println("Pre Increment: " + (++n));
        System.out.println("Post Increment: " + (n++));
        System.out.println("After Increment: " + n);
        System.out.println("Pre Decrement: " + (--n));
        System.out.println("Post Decrement: " + (n--));
        System.out.println("After Decrement: " + n);
        System.out.println("Logical NOT: " + !(n > 5));


        // 6. BITWISE OPERATORS
        System.out.println("\n=== BITWISE OPERATORS ===");

        int p = 5;
        int q = 3;

        System.out.println("Bitwise AND: " + (p & q));
        System.out.println("Bitwise OR: " + (p | q));
        System.out.println("Bitwise XOR: " + (p ^ q));
        System.out.println("Bitwise Complement: " + (~p));


        // 7. SHIFT OPERATORS
        System.out.println("\n=== SHIFT OPERATORS ===");

        int num = 8;

        System.out.println("Left Shift: " + (num << 1));
        System.out.println("Right Shift: " + (num >> 1));
        System.out.println("Unsigned Right Shift: " + (num >>> 1));


        // 8. TERNARY OPERATOR
        System.out.println("\n=== TERNARY OPERATOR ===");

        int age = 20;

        String result = (age >= 18)
                ? "Eligible for Voting"
                : "Not Eligible for Voting";

        System.out.println(result);


        // 9. INSTANCEOF OPERATOR
        System.out.println("\n=== INSTANCEOF OPERATOR ===");

        String name = "Java";

        System.out.println(name instanceof String);


        // 10. TYPE CASTING
        System.out.println("\n=== TYPE CASTING ===");

        double value = 10.75;

        int converted = (int) value;

        System.out.println("Original Value: " + value);
        System.out.println("Converted Value: " + converted);


        // 11. COMPOUND BITWISE ASSIGNMENT
        System.out.println("\n=== BITWISE ASSIGNMENT ===");

        int c = 5;

        c &= 3;
        System.out.println("AND Assignment: " + c);

        c = 5;
        c |= 3;
        System.out.println("OR Assignment: " + c);

        c = 5;
        c ^= 3;
        System.out.println("XOR Assignment: " + c);


        // 12. SHIFT ASSIGNMENT
        System.out.println("\n=== SHIFT ASSIGNMENT ===");

        int s = 8;

        s <<= 1;
        System.out.println("Left Shift Assignment: " + s);

        s >>= 1;
        System.out.println("Right Shift Assignment: " + s);

        s >>>= 1;
        System.out.println("Unsigned Shift Assignment: " + s);


        System.out.println("\n=== ALL OPERATORS COMPLETED ===");
	}

}
