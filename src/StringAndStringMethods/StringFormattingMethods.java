package StringAndStringMethods;

public class StringFormattingMethods {
	public static void main(String[] args) {
//		Important format specifiers:
//			Specifier	Purpose
//			%s	String
//			%d	Integer
//			%f	Floating-point number
//			%.2f	Two decimal places
//			%c	Character
//			%b	Boolean
//			%n	New line
		
		String name = "Abi";
        int age = 22;
        double salary = 25000.50;

        // 1. String.format() -> Returns a formatted String
        String result = String.format("Name: %s, Age: %d, Salary: %.2f",
                name, age, salary);

        System.out.println(result);

        // 2. formatted() -> Formats the current String using arguments (Java 15+)
        String result2 = "Name: %s, Age: %d, Salary: %.2f"
                .formatted(name, age, salary);

        System.out.println(result2);

        // 3. printf() -> 	Prints formatted output
        System.out.printf("Name: %s, Age: %d, Salary: %.2f%n",
                name, age, salary);

        // 4. System.out.printf() -> Prints formatted output to the console
        System.out.printf("Employee Name: %s%n", name);
	}
}
