package CheckedExceptionHandling;

public class InterruptedExceptionExample {

    public static void main(String[] args) {

        try {

            System.out.println("Program Started");

            Thread.sleep(3000);

            System.out.println("Program Completed");

        }
        catch (InterruptedException e) {

            System.out.println("Thread Interrupted");

        }

    }
}
