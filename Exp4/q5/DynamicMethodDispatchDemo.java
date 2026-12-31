//5. dynamic method dispatch
class Vehicle {
    void start() {
        System.out.println("Vehicle is starting...");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car starts with a key/button.");
    }
}

class Bike extends Vehicle {
    void start() {
        System.out.println("Bike starts with a kick/self-start.");
    }
}

public class DynamicMethodDispatchDemo {
    public static void main(String[] args) {
        Vehicle v;
        v = new Car();
        v.start();
        v = new Bike();
        v.start();
    }
}
