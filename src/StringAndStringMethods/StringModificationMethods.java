package StringAndStringMethods;

public class StringModificationMethods {
	public static void main(String[] args) {
		
		String str = "Java Hello Java";
		
		// replace() -> Replaces characters or text
		System.out.println(str.replace("Java", "World"));
		
		 // repeat() -> Repeats a String
        System.out.println("Java ".repeat(3));
		
		// replaceAll() -> Replaces text matching a regular expression
		System.out.println(str.replaceAll("Java", "World"));
		
		// replaceFirst() -> Replaces the first regex match
		System.out.println(str.replaceFirst("Java", "Python"));
		
		// substring() -> Extracts part of a String
		System.out.println(str.substring(11, 15));
		
		// concat()	-> Joins two Strings
		String s1 = "Hello";
		String s2 = "World";
		System.out.println(s1.concat(" ").concat(s2));
		
		// split()	-> Splits a String into an array
        //	split(" ")	 -> Split using one space
       //	split("  ") -> Split using two consecutive spaces
       //	split(",")	-> Split using comma
       //	split("-")-> Split using hyphen
       //	split("\\s+")-> Split using one or more whitespace characters
		 String s3 = "Surya  Abi  Seetha  Anu  Abisha  Vinitha";

	        String[] names = s3.split("  ");

	        for (String name : names) {
	            System.out.println(name);
		}
	        
	     // matches() -> Checks whether the entire String matches a regex
	        String str1 = "Java123";
	        System.out.println(str1.matches("Java123"));
	        System.out.println(str1.matches("[A-Za-z]+"));
	        System.out.println(str1.matches("[0-9]+"));
	}
}
