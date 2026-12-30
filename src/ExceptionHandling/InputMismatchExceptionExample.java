package ExceptionHandling;

import java.util.Scanner;
import java.util.InputMismatchException;

public class InputMismatchExceptionExample {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		try {
			
			System.out.println("Enter a number: ");
			int num = sc.nextInt();
			
			System.out.println("Number: " + num);
		}
		catch (InputMismatchException e) {
			System.out.println("Please enter integer value only");
		}
		sc.close();
	}
}
