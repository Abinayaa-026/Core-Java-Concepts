package StringAndStringMethods;

public class StringConversionMethods {

	public static void main(String[] args) {
		
		// String.valueOf() ->	Converts different data types into String
		int num = 100;
        double price = 99.50;
        boolean status = true;

        String s1 = String.valueOf(num);
        String s2 = String.valueOf(price);
        String s3 = String.valueOf(status);

        System.out.println(s1);
        System.out.println(s2);
        System.out.println(s3);
		
		// toCharArray() -> Converts String into character array
        String name = "Java";

        char[] ch = name.toCharArray();

        for (char c : ch) {
            System.out.println(c);
        }
        
        // getBytes() -> Converts String into byte array
        String name1 = "ABC";

        byte[] b = name1.getBytes();

        for (byte value : b) {
            System.out.println(value);
        }
        
        // join() -> Joins multiple Strings with a delimiter
        String result = String.join("-", "Java", "Python", "React");

        System.out.println(result);
	}
}
