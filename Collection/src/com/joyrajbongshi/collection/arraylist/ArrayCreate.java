package com.joyrajbongshi.collection.arraylist;

import java.util.*;

public class ArrayCreate {


    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        Collections.addAll(arr,3, 3, 1, 2, 3, 5, 2, 7, 4);
        arr.add(3, 10);

        for (int a : arr) {
            System.out.print(a + " ");
        }
        System.out.println();

        System.out.println(arr.size());

        System.out.println(arr.get(4)); // index value
        System.out.println(arr.getFirst()); // first value

        System.out.println(arr.getLast()); // last value
        System.out.println(arr.isEmpty());

        System.out.println(arr.set(1, 99));
        System.out.println(arr.remove(0));
        System.out.println(arr.removeFirst());
        System.out.println(arr.removeLast());

        System.out.println(arr);
        arr.addFirst(199);
        arr.addLast(199);
        System.out.println(arr);


//        Collections.sort(arr);
//        System.out.println(arr);
        arr.sort(Comparator.reverseOrder());
        System.out.println(arr);

        ArrayList<Integer> brr = new ArrayList<>(arr);

        for (int i = 0; i < brr.size(); i++) {
            System.out.print(brr.get(i) + " ");
        }
        System.out.println();

        brr.remove(0);
        System.out.println(brr);
        brr.clear();
        System.out.println(brr.isEmpty());

        brr.add(1);
        System.out.println(brr);
        brr.set(0, 2);
        System.out.println(brr);

    }
}
