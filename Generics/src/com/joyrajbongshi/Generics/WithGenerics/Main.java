package com.joyrajbongshi.Generics.WithGenerics;

//	Generic class
class Student<T> {

   // Type parameter
    T value;

    Student(T value) {
        this.value = value;
    }
    void display() {
        System.out.println(value);
    }
}

public class Main {

    public static void main(String[] args) {

        /*
        * new Student<>(100)	Diamond operator
        * Student<Integer>	Class working with Integer
        * Student<String>	Class working with String
        * Student<Double>	Class working with Double
        * */

        Student<Integer> s1 = new Student<>(100);
        Student<String> s2 = new Student<>("Joy");
        Student<Double> s3 = new Student<>(10.234);

        s1.display();
        s2.display();
        s3.display();

    }
}
