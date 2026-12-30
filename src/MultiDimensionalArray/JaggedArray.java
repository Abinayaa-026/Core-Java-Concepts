package MultiDimensionalArray;

import java.util.Scanner;
import java.util.Arrays;

// A jagged array is a 2D array in which each row can have a different number of columns.

public class JaggedArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int rows = sc.nextInt();

        int[][] arr = new int[rows][];

        // Assign different column sizes
        for (int i = 0; i < rows; i++) {

            System.out.print("Enter columns for row "
                    + i + ": ");

            int cols = sc.nextInt();

            arr[i] = new int[cols];
        }

        // Read elements
        for (int i = 0; i < rows; i++) {

            System.out.println("Enter row " + i + " elements:");

            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        // Display elements
        System.out.println("Jagged Array:");

        for (int i = 0; i < rows; i++) {
            System.out.println(Arrays.toString(arr[i]));
        }

        sc.close();
    }
}
