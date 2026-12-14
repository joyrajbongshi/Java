
// base class
class Vehicle {
    void shape (){
        System.out.println("This is a Vehicle");
    }
}

// derived class
class Car extends Vehicle {
    void shape () {
        System.out.println("This is small Car");
    }
}


public class SingleInheritance {

    public static void main(String[] args) {

        Vehicle v = new Car();
        v.shape();
    }
}
