public class Car extends Vehicle {
    private int doors;
    private String fuelType;

    public Car(String brand, int year, int doors, String fuelType) {
        super(brand, year);
        this.doors = doors;
        this.fuelType = fuelType;
    }

    @Override
    public void startEngine() {
        System.out.println("Car " + getBrand() + ": engine started with the push of a button.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Car " + getBrand() + ": engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Car, doors: " + doors + ", fuel: " + fuelType);
    }
}
