package ExceptionHandling;

public class ClassCastExample {

    public static void main(String[] args) {

        try {

            Object obj = "Java";

            Integer num = (Integer) obj;

            System.out.println(num);

        }
        catch (ClassCastException e) {

            System.out.println("Invalid type casting");
            System.out.println(e);

        }

    }
}
