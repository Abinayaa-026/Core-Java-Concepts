package MathAndMathFunctions;

public class TrignometricMethods {

    public static void main(String[] args) {

        // 1. sin() - Returns the sine value of an angle
        // Syntax: Math.sin(radians);

        double angle = 30;

        // Convert degrees into radians
        double radians = Math.toRadians(angle);

        System.out.println("Sine: " + Math.sin(radians));


        // 2. cos() - Returns the cosine value of an angle
        // Syntax: Math.cos(radians);

        System.out.println("Cosine: " + Math.cos(radians));


        // 3. tan() - Returns the tangent value of an angle
        // Syntax: Math.tan(radians);

        System.out.println("Tangent: " + Math.tan(radians));


        // 4. asin() - Returns the inverse sine value in radians
        // Syntax: Math.asin(value);

        double value1 = 0.5;

        double result1 = Math.asin(value1);

        System.out.println("Inverse Sine: " + result1);


        // 5. acos() - Returns the inverse cosine value in radians
        // Syntax: Math.acos(value);

        double value2 = 0.5;

        double result2 = Math.acos(value2);

        System.out.println("Inverse Cosine: " + result2);


        // 6. atan() - Returns the inverse tangent value in radians
        // Syntax: Math.atan(value);

        double value3 = 1;

        double result3 = Math.atan(value3);

        System.out.println("Inverse Tangent: " + result3);


        // 7. toRadians() - Converts degrees into radians
        // Syntax: Math.toRadians(degrees);

        double degrees = 90;

        double rad = Math.toRadians(degrees);

        System.out.println("Radians: " + rad);


        // 8. toDegrees() - Converts radians into degrees
        // Syntax: Math.toDegrees(radians);

        double radianValue = Math.PI;

        double deg = Math.toDegrees(radianValue);

        System.out.println("Degrees: " + deg);

    }
}