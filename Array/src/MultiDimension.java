
import java.util.*;
import java.io.*;
import java.math.*;

public class MultiDimension {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the rows number: ");
        int rows = sc.nextInt();

        System.out.print("Enter the columns number: ");
        int cols =  sc.nextInt();

        int[][] arr = new int[rows][cols];
        System.out.println("Enter the elements for 2D array : ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                arr[i][j] = sc.nextInt();
            }
        }

        System.out.println("Printing the 2D array: ");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();

    }


}
