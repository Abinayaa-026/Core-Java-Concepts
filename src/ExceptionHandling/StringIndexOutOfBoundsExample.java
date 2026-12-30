package ExceptionHandling;

public class StringIndexOutOfBoundsExample {

	public static void main(String[] args) {
		
		try {
			String name = "Java";
			
			System.out.println(name.charAt(10));
		}
		catch (StringIndexOutOfBoundsException e) {
			System.out.println("Invalid String index");
		}
		System.out.println("Program Completed");
	}
}
