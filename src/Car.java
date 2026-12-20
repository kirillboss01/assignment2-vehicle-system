/**
 * Car is a subclass of Vehicle (direct inheritance).
 */
public class Car extends Vehicle {
    // Fields that only a car has
    private int doors;
    private String fuelType;

    // Constructor: super(brand, year) calls the Vehicle constructor (constructor chaining)
    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    // Overrides the abstract method from Vehicle
    @Override
    public void startEngine() {
        System.out.println("Car " + getBrand() + ": engine started with the push of a button.");
    }

    // Overrides the abstract method from Vehicle
    @Override
    public void stopEngine() {
        System.out.println("Car " + getBrand() + ": engine stopped.");
    }

    // Overrides displayInfo: first the parent info, then the car details
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car, doors: " + doors + ", fuel: " + fuelType);
    }
}
