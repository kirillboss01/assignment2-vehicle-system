/**
 * Driver class.
 * A driver has a name and a license number.
 * One Driver object can be used by several vehicles (aggregation).
 */
public class Driver {
    // Private fields: other classes can't change them directly (encapsulation)
    private String name;
    private String licenseNumber;

    // Constructor: sets the name and the license number
    public Driver(String name, String licenseNumber) {
        this.name = name;
        this.licenseNumber = licenseNumber;
    }

    // Getter for the name
    public String getName() {
        return name;
    }

    // Default access (no modifier): can be used only inside the same package
    String getLicenseNumber() {
        return licenseNumber;
    }

    // Prints the driver information
    public void displayDriverInfo() {
        System.out.println("Driver: " + name + ", license: " + licenseNumber);
    }
}
