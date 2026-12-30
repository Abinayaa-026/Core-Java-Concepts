package MultiDimensionalArray;

import java.util.Scanner;
import java.util.Arrays;

public class FourDArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter blocks: ");
        int a = sc.nextInt();

        System.out.print("Enter layers: ");
        int b = sc.nextInt();

        System.out.print("Enter rows: ");
        int c = sc.nextInt();

        System.out.print("Enter columns: ");
        int d = sc.nextInt();

        int[][][][] arr = new int[a][b][c][d];

        // Read elements
        for (int i = 0; i < a; i++) {
            for (int j = 0; j < b; j++) {
                for (int k = 0; k < c; k++) {
                    for (int l = 0; l < d; l++) {

                        arr[i][j][k][l] = sc.nextInt();
                    }
                }
            }
        }

        // Display elements
        System.out.println("4D Array:");

        System.out.println(Arrays.deepToString(arr));

        sc.close();
    }
}
