
import java.util.*;
import java.io.*;
import java.math.*;

class stdDetails{

    private  int id;
    private String name;

    public void setIdName(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    void view() {
        System.out.println("Name : " + name + " Id : " + id);
    }
}

public class EncapsulationPractice {

    public static void main(String[] args) {

        stdDetails s1 = new stdDetails();
        s1.setIdName(1, "Joy");
        s1.view();
    }
}
