/**
 * Truck is a subclass of Vehicle (direct inheritance).
 */
public class Truck extends Vehicle {
    // Fields that only a truck has
    private double capacity;
    private int numAxles;

    // Constructor: super(brand, year) calls the Vehicle constructor
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

    // Overrides the abstract method from Vehicle
    @Override
    public void startEngine() {
        System.out.println("Truck " + getBrand() + ": diesel engine started, warming up.");
    }

    // Overrides the abstract method from Vehicle
    @Override
    public void stopEngine() {
        System.out.println("Truck " + getBrand() + ": engine stopped.");
    }

    // Overrides displayInfo: first the parent info, then the truck details
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck, capacity: " + capacity + " t, axles: " + numAxles);
    }
}
