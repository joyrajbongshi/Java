import java.util.*;
import java.io.*;
import java.math.*;

class Programmer{
    private String name;
    public void setName(String name) {
        this.name = name;
    }
    public String getName() {
        return name;
    }
    void display() {
        System.out.println("Name : " + name);
    }
}

public class Encapsulation {
    public static void main(String[] args) {

        Programmer p1 = new Programmer();
        p1.setName("Joy Rajbongshi");
        p1.display();
    }
}
