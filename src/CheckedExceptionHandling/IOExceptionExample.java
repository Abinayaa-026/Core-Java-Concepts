package CheckedExceptionHandling;

import java.io.IOException;

public class IOExceptionExample {

    public static void main(String[] args) {

        try {

            throw new IOException("Input Output Error");

        }
        catch (IOException e) {

            System.out.println("IOException Handled");
            System.out.println(e.getMessage());

        }

    }
}
