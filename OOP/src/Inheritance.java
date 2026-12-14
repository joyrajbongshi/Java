class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog makes barks");
    }
}

class Cat extends Animal {
    void sound() {
        System.out.println("Cat makes meows");
    }
}

class Cow extends Animal {
    void sound() {
        System.out.println("Cow makes moos");
    }
}

public class Inheritance {

    public static void main(String[] args) {

        Animal a = new Dog();
        a.sound();

        a = new Cat();
        a.sound();

        a = new Cow();
        a.sound();

    }
}
