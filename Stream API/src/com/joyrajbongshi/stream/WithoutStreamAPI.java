package com.joyrajbongshi.stream;

import java.lang.reflect.Array;
import java.util.*;

public class WithoutStreamAPI {

    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>(Arrays.asList(1, 2, 3, 4 , 5, 6));

        for (int num : arr) {
            if (num % 2 == 0) {
                System.out.println(num * num);
            }
        }
        
    }

}
