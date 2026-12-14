import java.util.*;
import java.io.*;
import java.math.*;

class practiceStd{

    private int id;
    private String name;

    public void setInfo(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    void display() {
        System.out.println("Student id : " + id + " -> Student Name : " + name);
    }

}

public  class Practice {

    public static void main(String[] args) {

        practiceStd s1 = new practiceStd();
        s1.setInfo(1, "Joy Rajbongshi");

        s1.display();

    }

}