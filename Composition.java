public class Composition {
    public static void main(String[] args) {
        Car car = new Car();
        car.start();
    }
}

class Car {
    // Each car creates and keeps its own engine.
    private final Engine engine = new Engine();

    public void start() {
        engine.start();
    }
}

class Engine {
    public void start() {
        System.out.println("The engine starts.");
    }
}
