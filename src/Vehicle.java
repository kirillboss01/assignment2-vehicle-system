/**
 * Abstract superclass for all vehicles.
 * It can't be created with "new", only its subclasses can.
 * Every vehicle has a Driver inside (composition).
 */
public abstract class Vehicle {
    // private: only this class can use the brand directly
    private String brand;
    // protected: subclasses can use the year directly
    protected int year;
    // The driver of this vehicle (can be null if nobody is assigned)
    private Driver driver;

    // Constructor: subclasses call it with super(brand, year)
    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    // Abstract methods: no body here, every subclass must write its own version
    public abstract void startEngine();

    public abstract void stopEngine();

    // Normal method: prints the brand and the year
    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    // Getter for the brand
    public String getBrand() {
        return brand;
    }

    // Getter for the driver
    public Driver getDriver() {
        return driver;
    }

    // Assigns a driver to this vehicle
    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    // Default access: checks if a driver is assigned (used to avoid null errors)
    boolean hasDriver() {
        return driver != null;
    }

    // Prints the driver info, or a message if there is no driver
    public void displayDriverInfo() {
        if (hasDriver()) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned to " + brand);
        }
    }
}
