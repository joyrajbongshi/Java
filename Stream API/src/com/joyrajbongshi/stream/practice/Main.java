
package com.joyrajbongshi.stream.practice;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        List<String> names =
                Arrays.asList("Joy", "Rahim", "Karim");

        names.stream()
                .forEach(name -> System.out.println(name));
    }
}