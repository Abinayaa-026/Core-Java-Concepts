package StringAndStringMethods;

public class StringComparisonMethods {
	public static void main(String[] args) {
		
		String s1 = new String("Surya");
		String s2 = new String("Surya");
		String s3 = "surya";
		
		// equals() -> Compares string content
		System.out.println(s1.equals(s2));
		
		// equalsIgnoreCase()	-> Compares without considering uppercase/lowercase
		System.out.println(s1.equalsIgnoreCase(s3));
		
		// compareTo()->	Compares strings lexicographically
		System.out.println(s1.compareTo(s2));
		
		// compareToIgnoreCase() -> Compares ignoring case
		System.out.println(s1.compareToIgnoreCase(s2));
		
		// contains()->	Checks whether text is present
		System.out.println(s1.contains("ur"));
		
		// startsWith()-> Checks starting characters
		System.out.println(s1.startsWith("Su"));
		
		// endsWith() -> Checks ending characters
		System.out.println(s1.endsWith("ya"));	
		
		// Difference between == and equals()
		System.out.println(s1 == s2); // == compares object references
		System.out.println(s1.equals(s2)); // equals() compares String content. 
	}
}
