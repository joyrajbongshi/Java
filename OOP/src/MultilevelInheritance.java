
// base class 1
class VehicleMulti {
    VehicleMulti() {
        System.out.println("This is a Vehicle");
    }
}

// base class 2
class FourWheeler extends VehicleMulti {
    FourWheeler() {
        System.out.println("4 Wheeler Vehicles");
    }
}

// derived class
class CarMulti extends FourWheeler {
    CarMulti () {
        System.out.println("This 4 Wheeler Vehicle is a Car");
    }
}

public class MultilevelInheritance {
    public static void main(String[] args) {

        CarMulti c1 = new CarMulti();

    }
}
