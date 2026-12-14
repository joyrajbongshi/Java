
import java.util.*;
import java.math.*;
import java.io.*;


public class Practice {

    static void main(String[] args) {

        String str1 = "MOM";
        StringBuilder str2 = new StringBuilder("MOM");

        str2.reverse();
        if (str1.equals(str2.toString())) {
            System.out.println("This is Palindrome String");
        }
        else {
            System.out.println("This is not Palindrome String");
        }

    }
}
