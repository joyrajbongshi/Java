package com.joyrajbongshi.collection.set;

import java.util.*;

public class Hash {

    public static void main(String[] args) {

        HashSet <Integer> hs = new HashSet<>();
        hs.add(1);
        hs.add(2);
        Collections.addAll(hs, 2, 3, 5, 2, 3);


        System.out.println(hs);


        HashSet<String> hs2 = new HashSet<>();
        hs2.add("ABB");
        hs2.add("ABB");
        hs2.add("AB");
        hs2.add("A");
        hs2.add("B");
        hs2.add("z");

        System.out.println(hs2);

        hs2.remove("ABB");
        hs2.remove("AB");

        System.out.println(hs2);


    }
}
