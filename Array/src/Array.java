
import java.util.*;
import java.io.*;
import java.math.*;

public class Array {

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};
        int n = arr.length;

        for (int i : arr) {
            System.out.print(i + " ");
        }

        System.out.println();

        String[] s = {
                "Joy",
                "kumar",
                "Rajbongshi"
        };

        for (int i =0 ; i < s.length; i++) {
            System.out.print(s[i] + " ");
        }
        System.out.println();

    }

}
