
import java.util.*;
import java.io.*;
import java.math.*;

// create student class
class Student{

    // variable declare
    int id;
    String name;

    public Student(int id, String name) { // constructor created
        this.id = id;
        this.name = name;
    }

    public void display() { // create user-define instance method
        System.out.println("Student id : " + id + ", Student Name : " + name);
    }

}

// main class method
public class Class {

    public static void main(String[] args) {

        // s1 is reference variable
        Student s1 = new Student (1, "Joy"); // object create

        s1.display(); // method call

        // multiple object data
        Student s2 = new Student(2, "Alice");
        Student s3 = new Student(3, "Bob");
        Student s4 = new Student(4, "John");

        s2.display();
        s3.display();
        s4.display();

    }
}
