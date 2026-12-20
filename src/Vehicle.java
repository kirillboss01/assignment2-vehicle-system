public abstract class Vehicle {
    private String brand;
    protected int year;
    private Driver driver;

    public Vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }

    public abstract void startEngine();

    public abstract void stopEngine();

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", year: " + year);
    }

    public String getBrand() {
        return brand;
    }

    public Driver getDriver() {
        return driver;
    }

    public void setDriver(Driver driver) {
        this.driver = driver;
    }

    boolean hasDriver() {
        return driver != null;
    }

    public void displayDriverInfo() {
        if (hasDriver()) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned to " + brand);
        }
    }
}
