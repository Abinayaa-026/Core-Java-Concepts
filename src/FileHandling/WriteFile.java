package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class WriteFile {

    public static void main(String[] args) throws IOException {

        FileWriter fw = new FileWriter("sample.txt");

        fw.write("Welcome to Java File Handling");
        fw.write("\nLearning Java Programming");

        fw.close();

        System.out.println("Data Written Successfully");
    }
}