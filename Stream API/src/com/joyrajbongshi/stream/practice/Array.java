package com.joyrajbongshi.stream.practice;

import java.util.*;

public class Array {

    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10));

        arr.forEach(System.out::println);
        arr.forEach(val -> System.out.print(val + " "));

        System.out.println();

        arr.stream()
                .filter(val -> val > 5)
                .forEach(System.out::println);


//        arr.stream()
//                .filter(val -> val % 2 == 0)
//                .map(val -> val * val)
//                .forEach(val -> System.out.print(val + " "));

    }

}
