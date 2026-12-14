package com.joyrajbongshi.lambdaexpression;

interface Std {
    void details (String name, int age);
}

public class Info {
    public static void main(String[] args) {

        Std s1 = (name, age) -> {
            System.out.println("Name : " + name);
            System.out.println("Age : " + age);
        };

        s1.details("Joy", 27);
    }
}
