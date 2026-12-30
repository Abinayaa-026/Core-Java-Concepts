package com.java.basics;

public class PatternPrograms {
	
	public static void main(String[] args) {

        int n = 5;

        // 1. Square Star
        System.out.println("1. Square Star");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 2. Right Triangle
        System.out.println("\n2. Right Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 3. Inverted Triangle
        System.out.println("\n3. Inverted Triangle");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 4. Right-Aligned Triangle
        System.out.println("\n4. Right-Aligned Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }

        // 5. Pyramid
        System.out.println("\n5. Pyramid");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 6. Diamond
        System.out.println("\n6. Diamond");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }

        // 7. Increasing Number Triangle
        System.out.println("\n7. Increasing Number Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // 8. Same Number Triangle
        System.out.println("\n8. Same Number Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }

        // 9. Inverted Number Triangle
        System.out.println("\n9. Inverted Number Triangle");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }

        // 10. Continuous Number Triangle
        System.out.println("\n10. Continuous Number Triangle");
        int count = 1;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(count++ + " ");
            }
            System.out.println();
        }

        // 11. Increasing Alphabet Triangle
        System.out.println("\n11. Increasing Alphabet Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((char) ('A' + j - 1) + " ");
            }
            System.out.println();
        }

        // 12. Same Alphabet Triangle
        System.out.println("\n12. Same Alphabet Triangle");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print((char) ('A' + i - 1) + " ");
            }
            System.out.println();
        }

        // 13. Continuous Alphabet Sequence
        System.out.println("\n13. Continuous Alphabet Sequence");
        char ch = 'A';
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(ch++ + " ");
            }
            System.out.println();
        }

        // 14. Reverse Alphabet Triangle
        System.out.println("\n14. Reverse Alphabet Triangle");
        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print((char) ('A' + j - 1) + " ");
            }
            System.out.println();
        }

        // 15. Alphabet Square
        System.out.println("\n15. Alphabet Square");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((char) ('A' + j - 1) + " ");
            }
            System.out.println();
        }

        // 16. Same Row Alphabet Square
        System.out.println("\n16. Same Row Alphabet Square");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print((char) ('A' + i - 1) + " ");
            }
            System.out.println();
        }
    }

}
