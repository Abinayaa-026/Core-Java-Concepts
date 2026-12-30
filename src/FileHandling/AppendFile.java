package FileHandling;

import java.io.FileWriter;
import java.io.IOException;

public class AppendFile {

	public static void main(String[] args) throws IOException {
		
		FileWriter fw = new FileWriter("sample.txt", true);
		
		fw.write("\nLearning Advanced Java");
		
		fw.close();
		
		System.out.println("Data Appended Successfully");
	}
}
