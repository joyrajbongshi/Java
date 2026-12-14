package com.joyrajbongshi.wrapper;

public class BoxingDemo {

    public static void main(String[] args) {

        int num = 10;

        // Approach 1 (not recommender) - with the help of constructor
        Integer integer = new Integer(num);
        Double doubleObj = new Double(3.14);

        // Approach 1  - with the help of valuOf()
        Integer integer1 = Integer.valueOf(num);
        Double doubleOb1 = Double.valueOf("3.14");



    }
}
