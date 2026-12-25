public class Truck extends Vehicle {
    private double capacity;
    private int numAxles;

   
    public Truck(String brand, int year, double capacity, int numAxles) {
        super(brand, year);
        this.capacity = capacity;
        this.numAxles = numAxles;
    }

  
    @Override
    public void startEngine() {
        System.out.println("Truck " + getBrand() + ": diesel engine started, warming up.");
    }

 
    @Override
    public void stopEngine() {
        System.out.println("Truck " + getBrand() + ": engine stopped.");
    }


    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Type: Truck, capacity: " + capacity + " t, axles: " + numAxles);
    }
}
