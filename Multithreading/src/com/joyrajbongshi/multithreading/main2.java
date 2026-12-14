package com.joyrajbongshi.multithreading;

record Employee(int id, String name, double salary) {

}

public class main2 {

    public static void main(String[] args) {

        Employee e1 = new Employee(101, "Joy" , 50000);

        System.out.println(e1.id());
        System.out.println(e1.name());
        System.out.println(e1.salary());

    }





}
