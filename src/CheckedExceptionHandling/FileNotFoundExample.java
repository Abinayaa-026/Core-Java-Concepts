package CheckedExceptionHandling;

import java.io.FileReader;
import java.io.FileNotFoundException;

public class FileNotFoundExample {

    public static void main(String[] args) {

        try {

            FileReader file = new FileReader("sample.txt");

            System.out.println("File opened successfully");

            file.close();

        }
        catch (FileNotFoundException e) {

            System.out.println("File Not Found");

        }
        catch (Exception e) {

            System.out.println("Other Error Occurred");

        }

    }
}
