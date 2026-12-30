package CheckedExceptionHandling;

public class ClassNotFoundExample {

    public static void main(String[] args) {

        try {

            Class.forName("Student");

            System.out.println("Class Found");

        }
        catch (ClassNotFoundException e) {

            System.out.println("Class Not Found");

        }

    }
}
