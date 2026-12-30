package StringAndStringMethods;

public class BasicStringMethods {
	public static void main(String[] args) {
		
		String name = "Java Programming";
		
		// length() -> Returns the number of characters
		System.out.println(name.length());
		
		// charAt()	 -> Returns a character at a given index
		System.out.println(name.charAt(3));
		
		// toUpperCase() -> Converts to uppercase
		System.out.println(name.toUpperCase());
		
		// toLowerCase() -> Converts to lowercase
		System.out.println(name.toLowerCase());
		
		// trim() -> Removes leading and trailing spaces
		System.out.println(name.trim());
		
		// isEmpty() -> Checks whether the string is empty
		System.out.println(name.isEmpty());
		
		// isBlank() -> Checks whether the string is empty or whitespace-only (Java 11+)
		System.out.println(name.isBlank());
		
		// strip() -> Removes leading and trailing Unicode whitespace
		String str = "   Hello Java   ";
        System.out.println("Original: [" + str + "]");
        System.out.println("Strip: [" + str.strip() + "]");
        // stripLeading() ->	Removes leading whitespace
        System.out.println("Strip Leading: [" + str.stripLeading() + "]");
        // stripTrailing() ->	Removes trailing whitespace
        System.out.println("Strip Trailing: [" + str.stripTrailing() + "]");
	}
}
