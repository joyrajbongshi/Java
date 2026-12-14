
class Person {
    // Method that displays the
    // role of a person
    void role() {
        System.out.println("I am a Person");
    }
}

class Father extends Person {
    void role () {
        System.out.println("I am a Father");
    }
}

public class Polymorphism {
    public static void main(String[] args) {
        // creating a reference of type person
        // but initializing it with father class object
        Person p1 = new Father();

        // calling the role method. It calls the
        // overridden version in father class
        p1.role();
    }

}
