/**
 * Motorcycle is a subclass of Vehicle (direct inheritance).
 */
public class Motorcycle extends Vehicle {
    // Field that only a motorcycle has
    private boolean hasSidecar;

    // Constructor: super(brand, year) calls the Vehicle constructor
    public Motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }

    // Overrides the abstract method from Vehicle
    @Override
    public void startEngine() {
        System.out.println("Motorcycle " + getBrand() + ": engine started with a kick.");
    }

    // Overrides the abstract method from Vehicle
    @Override
    public void stopEngine() {
        System.out.println("Motorcycle " + getBrand() + ": engine stopped.");
    }

    // Overrides displayInfo: first the parent info, then the motorcycle details
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Motorcycle, sidecar: " + (hasSidecar ? "yes" : "no"));
    }
}
