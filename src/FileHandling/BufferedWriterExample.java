package FileHandling;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class BufferedWriterExample {

    public static void main(String[] args) throws IOException {

        BufferedWriter bw =
            new BufferedWriter(new FileWriter("student.txt"));

        bw.write("Student Name: Abi");

        bw.newLine();

        bw.write("Department: CSE");

        bw.newLine();

        bw.write("Mark: 90");

        bw.close();

        System.out.println("Student Details Saved");
    }
}