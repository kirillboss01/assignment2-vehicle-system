public class Main {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 2022, 4, "Petrol");
        Motorcycle motorcycle = new Motorcycle("Harley-Davidson", 2020, false);
        Truck truck = new Truck("Volvo", 2019, 18.5, 3);

        Driver driver1 = new Driver("Aidar Nurlanov", "KZ-123456");
        Driver driver2 = new Driver("Kirill Lapshin", "KZ-654321");

        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);

        Vehicle[] vehicles = {car, motorcycle, truck, new Car("BMW", 2023, 2, "Electric")};

        for (Vehicle vehicle : vehicles) {
            System.out.println("----------------------------------------");
            vehicle.startEngine();
            vehicle.displayInfo();
            vehicle.stopEngine();
        }

        System.out.println("========================================");
        System.out.println("Driver information:");
        for (Vehicle vehicle : vehicles) {
            System.out.print(vehicle.getBrand() + " -> ");
            vehicle.displayDriverInfo();
        }
    }
}
