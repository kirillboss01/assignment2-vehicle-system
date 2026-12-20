/**
 * Main program: creates vehicles and drivers and shows how they work together.
 */
public class Main {
    public static void main(String[] args) {
        // 1. Create objects of each subclass
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2020, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);

        // 2. Create drivers
        Driver driver1 = new Driver("Aidar Nurlanov", "KZ-123456");
        Driver driver2 = new Driver("Kirill Lapshin", "KZ-654321");

        // 3. Assign drivers to vehicles
        // driver1 is used by two vehicles (aggregation)
        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        // 4. Array of Vehicle that stores different types of vehicles (polymorphism)
        // The last car has no driver, to test the null check
        Vehicle[] vehicles = {car, motorcycle, truck, new Car("BMW", 2023, 2, "Electric")};

        // 5. Loop: start the engine, show info, stop the engine for each vehicle
        for (Vehicle vehicle : vehicles) {
            System.out.println("----------------------------------------");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        }

        // 6. Show the driver information for each vehicle
        System.out.println("========================================");
        System.out.println("Driver information:");
        for (Vehicle vehicle : vehicles) {
            System.out.print(vehicle.getBrand() + " -> ");
            vehicle.displayDriverInfo();
        }
    }
}
