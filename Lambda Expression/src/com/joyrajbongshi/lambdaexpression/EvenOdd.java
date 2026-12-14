package com.joyrajbongshi.lambdaexpression;

interface Check {
    void value(int num);
}
public class EvenOdd {
    public static void main(String[] args) {

        Check obj = (num) -> {
            if (num % 2 == 0) System.out.println("Number is Even");
            else System.out.println("Number is Odd");
        };
        obj.value(11);

    }

}
