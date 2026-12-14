package com.joyrajbongshi.Generics.WithGenerics;

class Box<T> {

    T value;

    Box (T value) {
        this.value = value;
    }
    void display() {
        System.out.println("Value : " + value);
    }
}
public class BoxMain {

    public static void main(String[] args) {

        Box<Integer> obj1 = new Box<>(100);
        Box<String> obj2 = new Box<>("Java");
        Box<Double> obj3 = new Box<>(25.5);
        Box<Character> obj4 = new Box<>('A');

    }

}
