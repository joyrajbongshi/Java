package com.joyrajbongshi.lambdaexpression;

interface  MyInterface {
    void show();
}
public class WithoutLambda {

    public static void main(String[] args) {

        MyInterface obj = new MyInterface() {
            @Override
            public void show() {
                System.out.println("Joy Rajbongshi");
            }
        };
        obj.show();

    }
}
