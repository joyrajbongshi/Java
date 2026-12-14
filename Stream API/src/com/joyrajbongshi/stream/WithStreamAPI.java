package com.joyrajbongshi.stream;

import java.util.*;

public class WithStreamAPI {

    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        Collections.addAll(arr, 1, 2, 3, 4, 5 , 6, 7, 8, 1, 5);


        // stream
        arr.stream()
                .filter(num -> num % 2 == 0)
                .map(num -> num * num)
                .forEach(System.out::println);


        // sorted array
        arr.stream()
                .sorted()
                .forEach( n -> System.out.print(n + " "));

        System.out.println();


        // district
        arr.stream()
                .distinct()
                .forEach(n -> System.out.print(n + " "));

        System.out.println();

        // count
        long cnt = arr.stream()
                .filter(n -> n == 1)
                .count();
        System.out.println(cnt);

        int sumAns = arr.stream()
                .mapToInt(Integer::intValue)
                .sum();
        System.out.println(sumAns);



    }

}
