package StringAndStringMethods;

public class StringSearchingMethods {
	public static void main(String[] args) {
		
		String str = "Java Programming";
		
		// indexOf() -> Finds the first occurrence index
		System.out.println(str.indexOf('a'));
		
		// lastIndexOf() -> Finds the last occurrence index
		System.out.println(str.lastIndexOf('a'));
		
		// charAt() -> Gets a character at an index
		System.out.println(str.charAt(0));
		
		// contains() -> Checks whether a substring exists
		System.out.println(str.contains("Java"));
	}

}
