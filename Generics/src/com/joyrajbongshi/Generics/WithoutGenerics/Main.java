package com.joyrajbongshi.Generics.WithoutGenerics;

class Student {

    Object value;

    //this is constructor
    Student (Object value) {
        this.value = value;
    }

    //this is method
    void display() {
        System.out.println(value);
    }

}

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student(100);
        Student s2 = new Student ("Joy");
        Student s3 = new Student (10.345);

        s1.display();
        s2.display();
        s3.display();

    }
}
