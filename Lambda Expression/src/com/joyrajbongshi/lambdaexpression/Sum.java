package com.joyrajbongshi.lambdaexpression;

interface Cal {
    int add (int a, int b);
}
public class Sum {

    public static void main(String[] args) {

        Cal cl = (a, b) -> a + b;
        System.out.println(cl.add(5, 2));

    }
}
