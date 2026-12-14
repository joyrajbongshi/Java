import java.io.*;

interface Vehicle {
    void changeGear(int a);
    void speedUp(int a);
    void applyBreaks(int a);
}

class Bicycle implements Vehicle {
    int speed;
    int gear;
    // change gear
    public void changeGear(int newGear) {
        gear = newGear;
    }
    // increase speed
    public void speedUp(int increment) {
        speed = speed + increment;
    }
    // decrease speed
    public void applyBreaks(int decrement) {
        speed = speed - decrement;
    }
    public void printState() {
        System.out.println("Speed: " + speed + " gear: " + gear);
    }
}

class Bike implements Vehicle {
    int speed;
    int gear;
    public void changeGear(int newGear) {
        gear =  newGear;
    }
    public void speedUp(int increment) {
        speed = speed + increment;
    }
    public void applyBreaks(int decrement) {
        speed = speed - decrement;
    }
    public void printSpeed() {
        System.out.println("Speed: " + speed + " gear: " + gear);
    }
}


public class InterfaceVehicle {


    public static void main(String[] args) {

        Bicycle b1 = new Bicycle();
        b1.changeGear(2);
        b1.speedUp(3);
        b1.applyBreaks(1);
        System.out.println("Bicycle present state: ");
        b1.printState();

        System.out.println();

        Bike b2 = new Bike();
        b2.changeGear(4);
        b2.speedUp(25);
        b2.applyBreaks(10);
        System.out.println("Bike present state: ");
        b2.printSpeed();

    }
}
