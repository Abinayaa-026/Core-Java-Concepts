package MethodsInJava;

import java.util.Arrays;

public class PredefinedMethods {

    public static void main(String[] args) {

        // String methods
        String name = "java programming";

        System.out.println("Length: " + name.length());
        System.out.println("Uppercase: " + name.toUpperCase());
        System.out.println("Lowercase: " + name.toLowerCase());
        System.out.println("Character: " + name.charAt(2));
        System.out.println("Substring: " + name.substring(5));

        // Math methods
        int a = 25;
        int b = 10;

        System.out.println("Maximum: " + Math.max(a, b));
        System.out.println("Minimum: " + Math.min(a, b));
        System.out.println("Square Root: " + Math.sqrt(a));
        System.out.println("Power: " + Math.pow(2, 3));

        // Arrays methods
        int[] numbers = {50, 10, 40, 20, 30};

        Arrays.sort(numbers);

        System.out.println("Sorted Array: " +
                Arrays.toString(numbers));
    }
}