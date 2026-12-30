package com.java.basics;

public class ForInFor {
	
	public static void main(String[] args) {

        // 1. Basic nested for loop
        System.out.println("1. Basic Nested Loop");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 3; j++) {
                System.out.print(i + " " + j + "   ");
            }
            System.out.println();
        }

        // 2. Square star pattern
        System.out.println("\n2. Square Star Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 3. Right triangle star pattern
        System.out.println("\n3. Right Triangle Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 4. Inverted triangle
        System.out.println("\n4. Inverted Triangle");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 5. Number triangle
        System.out.println("\n5. Number Triangle");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // 6. Same number triangle
        System.out.println("\n6. Same Number Triangle");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // 7. Multiplication table
        System.out.println("\n7. Multiplication Tables");
        for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
            System.out.println();
        }

        // 8. Reverse number triangle
        System.out.println("\n8. Reverse Number Triangle");
        for (int i = 5; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // 9. Pyramid star pattern
        System.out.println("\n9. Pyramid Pattern");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 10. 1 to 5 number square
        System.out.println("\n10. Number Square");
        for (int i = 1; i <= 5; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

}
