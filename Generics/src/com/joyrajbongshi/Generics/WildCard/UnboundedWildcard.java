package com.joyrajbongshi.Generics.WildCard;

// Define: Wildcards (?) allow us to work with different types of generic objects without specifying an exact type.
// Define: An unbounded wildcard means you can accept a generic object of any type.

import java.util.*;

public class UnboundedWildcard {

    static void display (List<?> list) {

        for (Object value : list) {
            System.out.println(value);
        }

    }

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 20, 30);
        List<String> names = Arrays.asList("Joy", "Rahim", "Karim");

        display(numbers);
        display(names);

    }

}
