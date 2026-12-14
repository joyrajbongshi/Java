package com.joyrajbongshi.lambdaexpression;

interface MyInterface2 {
    void show();
}
public class WithInterface {
    public static void main(String[] args) {

        MyInterface2 obj = ()  -> {
            System.out.println("Joy Rajbongshi");
        };
        obj.show();
    }
}
