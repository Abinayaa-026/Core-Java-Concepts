package ExceptionHandling;

public class MultipleCatchExample {

	public static void main(String[] args) {
		
		try {
			int arr[] = {10, 20, 30};
			
			int result = 10 / 0;
			
			System.out.println(arr[5]);
		}
		catch (ArithmeticException e) {
			System.out.println("Arithmetic Exception");
		}
		catch (ArrayIndexOutOfBoundsException e) {
			System.out.println("Array Exception");
		}
		catch (Exception e) {
			System.out.println("General Exception");
		}
	}
}
