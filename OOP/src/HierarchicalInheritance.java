

class VehicleH {
    VehicleH() {
        System.out.println("This is a Vehicle");
    }
}

class CarH extends VehicleH {
    CarH () {
        System.out.println("This Vehicle is Car");
    }
}

class Bus extends VehicleH {
    Bus () {
        System.out.println("This is Vehicle is Bus");
    }
}

public class HierarchicalInheritance {

    public static void main(String[] args) {

        CarH c1 = new CarH();
        Bus b1 = new Bus();

    }
}
