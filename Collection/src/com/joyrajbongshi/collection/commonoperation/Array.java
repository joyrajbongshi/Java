package com.joyrajbongshi.collection.commonoperation;

import java.util.*;
public class Array {
    public static void main(String[] args) {

        ArrayList<Integer> arr = new ArrayList<>();

        Collections.addAll(arr,10, 10, 30, 10, 10);

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of array : ");
        int num = sc.nextInt();

        System.out.print("Enter the elements of array : ");
        for (int i = 0; i < num; i++) {
            int element = sc.nextInt();
            arr.add(element);
        }
        System.out.println("Print the array : " + arr);

        if (arr.size() >= 5) {
            Collections.swap(arr,  3, 5);
            System.out.println("After swap the array : " + arr);
        }

        Collections.sort(arr);
        System.out.println("Sorted the array : " + arr);

        int binarySearch1 = Collections.binarySearch(arr, 30);
        System.out.println("Searching element in binary search : " + binarySearch1);

        int binarySearch2 = Collections.binarySearch(arr, 9);
        System.out.println("Searching element in binary search : " + binarySearch2);

        int freq = Collections.frequency(arr, 10);
        System.out.println("For 10 frequency : " + freq);

        Collections.reverse(arr);
        System.out.println("Sorted the reverse : " + arr);

       // arr.sort(Collections.reverseOrder());
       // System.out.println(arr);


        System.out.println("Minimum element : " + Collections.min(arr));
        System.out.println("Maximum element : " + Collections.max(arr));

    }

}
