package MathAndMathFunctions;

public class ImportantMathMethods {

    public static void main(String[] args) {

        // 1. abs() - Returns the absolute value of a number
        // Syntax: Math.abs(number);

        int num1 = -10;
        System.out.println("Absolute Value: " + Math.abs(num1));


        // 2. max() - Returns the maximum value between two numbers
        // Syntax: Math.max(a, b);

        int a = 10;
        int b = 20;
        System.out.println("Maximum Value: " + Math.max(a, b));


        // 3. min() - Returns the minimum value between two numbers
        // Syntax: Math.min(a, b);

        System.out.println("Minimum Value: " + Math.min(a, b));


        // 4. sqrt() - Returns the square root of a number
        // Syntax: Math.sqrt(number);

        double num2 = 25;
        System.out.println("Square Root: " + Math.sqrt(num2));


        // 5. cbrt() - Returns the cube root of a number
        // Syntax: Math.cbrt(number);

        double num3 = 27;
        System.out.println("Cube Root: " + Math.cbrt(num3));


        // 6. pow() - Returns the base raised to the exponent
        // Syntax: Math.pow(base, exponent);

        double base = 2;
        double exponent = 3;
        System.out.println("Power: " + Math.pow(base, exponent));


        // 7. round() - Rounds a decimal to the nearest integer
        // Syntax: Math.round(number);

        double num4 = 4.6;
        System.out.println("Rounded Value: " + Math.round(num4));


        // 8. ceil() - Rounds a decimal value upward
        // Syntax: Math.ceil(number);

        double num5 = 4.2;
        System.out.println("Ceiling Value: " + Math.ceil(num5));


        // 9. floor() - Rounds a decimal value downward
        // Syntax: Math.floor(number);

        double num6 = 4.8;
        System.out.println("Floor Value: " + Math.floor(num6));


        // 10. random() - Generates a random decimal from 0.0 to less than 1.0
        // Syntax: Math.random();

        System.out.println("Random Number: " + Math.random());


        // 11. signum() - Returns the sign of a number
        // Syntax: Math.signum(number);

        double num7 = -5;
        System.out.println("Sign: " + Math.signum(num7));

    }
}