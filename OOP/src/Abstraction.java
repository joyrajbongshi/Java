abstract class VehicleAbs {

    //abstract method
    abstract void start();
}

// concrete class
class CarAbs extends VehicleAbs {
    void start() {
        System.out.println("Car Start with a key or button ");
    }
}

public class Abstraction {

    public static void main(String[] args) {

        VehicleAbs v1 = new CarAbs();
        v1.start();
    }
}
