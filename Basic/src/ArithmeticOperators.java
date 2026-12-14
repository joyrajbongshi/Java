// java packages
import java.io.*;
import java.util.Scanner;

public class ArithmeticOperators {


    public static void main(String[] args) {

        //input class
        Scanner sc = new Scanner(System.in);

        // input from user
        System.out.print("Enter the first number : ");
        int a = sc.nextInt();
        System.out.print("Enter the second number : ");
        int b = sc.nextInt();

        // Addition(+)
        System.out.println("The two values addition are : " + (a + b));

        // Subtraction(-)
        int sub = Math.abs(a - b); // safe when if greater b value for a
        System.out.println("The two values subtraction are : " + sub);

        // Multiplication(*)
        System.out.println("The two values multiplication are : " + (a * b));

        // Division(/)
        System.out.println("The two values Division are : " + (a / b));

        // Modulus(%)
        System.out.println("The two values Modulus are : " + (a % b));


    }
}
