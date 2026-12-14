package com.joyrajbongshi.collection.commonoperation;

import java.util.*;

public class StringArray {
    public static void main(String[] args) {

        ArrayList<String> student = new ArrayList<>();

        student.add("Alex");
        student.add("Bob");
        student.add("Donald");

        Collections.addAll(student, "Putin", "Macro", "Jessy", "NewStudent");
        System.out.println(student);

        Collections.replaceAll(student, "NewStudent", "Jaqueline");
        System.out.println(student);

        Collections.sort(student);
        System.out.println(student);

        Collections.reverse(student);
        System.out.println(student);

        Collections.swap(student, 0, 3);
        System.out.println(student);

    }

}
