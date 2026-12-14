package com.joyrajbongshi.collection.set;

import java.util.*;

public class Tree {

    public static void main(String[] args) {

        TreeSet<Integer> ts = new TreeSet<>();

        ts.add(10);
        ts.add(12);
        ts.add(12);

        Collections.addAll(ts, 12, 1, 23, 21, 13);

        System.out.println(ts);

    }

}
