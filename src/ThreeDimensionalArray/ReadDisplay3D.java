package ThreeDimensionalArray;

import java.util.Scanner;
import java.util.Arrays;

public class ReadDisplay3D {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter layers: ");
        int layers = sc.nextInt();

        System.out.print("Enter rows: ");
        int rows = sc.nextInt();

        System.out.print("Enter columns: ");
        int cols = sc.nextInt();

        int[][][] arr = new int[layers][rows][cols];

        // Read elements
        for (int i = 0; i < layers; i++) {

            System.out.println("Layer " + (i + 1));

            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {

                    arr[i][j][k] = sc.nextInt();
                }
            }
        }

        // Display elements
        for (int i = 0; i < layers; i++) {

            System.out.println("Layer " + (i + 1));

            for (int j = 0; j < rows; j++) {
                for (int k = 0; k < cols; k++) {

                    System.out.print(arr[i][j][k] + " ");
                }
                System.out.println();
            }
        }

        // Display using Arrays.deepToString()
        System.out.println(Arrays.deepToString(arr));

        sc.close();
    }
}
