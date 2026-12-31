public class Aggregation {
    public static void main(String[] args) {
        Driver driver = new Driver("Amina");
        RentalCar firstCar = new RentalCar("Toyota", driver);
        firstCar.drive();

        // The same driver can switch to another car.
        RentalCar secondCar = new RentalCar("Kia", driver);
        secondCar.drive();
    }
}

class Driver {
    private final String name;

    public Driver(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }
}

class RentalCar {
    private final String model;
    private final Driver driver;

    public RentalCar(String model, Driver driver) {
        this.model = model;
        this.driver = driver;
    }

    public void drive() {
        System.out.println(driver.getName() + " drives a " + model + ".");
    }
}
