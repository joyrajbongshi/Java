import java.util.*;
import java.io.*;
import java.math.*;

public class Main {

    public static void main(String[] args) {

        String s1 = "Joy";
        String s2 = "Rajbongshi";

        System.out.println(s1);
        System.out.println(s2);

        String s3 = s1 + s2;
        System.out.println(s3);


        System.out.println(s1 != s2 ? "Not Equal" : "Equal");

        System.out.println(s1.length());
        System.out.println(s1.charAt(2));

        char [] s2Array = s2.toCharArray();
        for (char ch : s2Array) {
            System.out.print(ch + " ");
        }
        System.out.println();

        byte[] s2Byte = s2.getBytes();

        for (byte ch : s2Byte) {
            System.out.print(ch + " ");
        }

        System.out.println(s2.compareTo(s1));
        System.out.println(s2.toUpperCase());
        System.out.println(s2);
        System.out.println(s2.trim());
        System.out.println(s3.substring(2, 6));
    }
}
