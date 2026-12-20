# Assignment 2: Vehicle Management System

**Author:** Lapshin Kirill, ST-2607
**Course:** Object-Oriented Programming, Astana IT University

## A. Project Overview

### Purpose
The Vehicle Management System is a small Java console application that models different kinds of vehicles and the drivers who operate them. Its purpose is to demonstrate the core OOP principles from the course: inheritance, method overriding, abstraction, composition and aggregation.

### Summary of OOP concepts
- **Abstraction:** `Vehicle` is an abstract class. It declares the abstract methods `startEngine()` and `stopEngine()` and provides the concrete method `displayInfo()`.
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle` (direct inheritance). Each one calls `super(brand, year)` in its constructor.
- **Composition:** every `Vehicle` holds a `Driver` reference in a private field and exposes it only through `setDriver()`, `getDriver()` and `displayDriverInfo()`.
- **Aggregation:** a single `Driver` object can be shared by several vehicles. In `Main`, `driver1` drives both the `Car` and the `Truck`, and the driver exists independently of any vehicle.
- **Null safety:** `Vehicle.displayDriverInfo()` checks whether a driver is assigned before using it, so a vehicle without a driver does not cause a `NullPointerException`.

## B. Class Hierarchy

```mermaid
classDiagram
    class Vehicle {
        <<abstract>>
        -String brand
        #int year
        -Driver driver
        +startEngine()* void
        +stopEngine()* void
        +displayInfo() void
        +getBrand() String
        +setDriver(Driver) void
        +getDriver() Driver
        ~hasDriver() boolean
        +displayDriverInfo() void
    }
    class Car {
        -int doors
        -String fuelType
    }
    class Motorcycle {
        -boolean hasSidecar
    }
    class Truck {
        -double capacity
        -int numAxles
    }
    class Driver {
        -String name
        -String licenseNumber
        +displayDriverInfo() void
        ~getLicenseNumber() String
    }
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle "1" *-- "0..1" Driver : has
```

### Superclass and subclasses
- **Vehicle** (abstract superclass): stores `brand`, `year` and the assigned `Driver`. It cannot be instantiated directly.
- **Car**: adds `doors` and `fuelType`.
- **Motorcycle**: adds `hasSidecar`.
- **Truck**: adds `capacity` and `numAxles`.
- **Driver**: a standalone class with `name` and `licenseNumber`.

### Overridden methods
| Method | Car | Motorcycle | Truck |
|---|---|---|---|
| `startEngine()` | push-button start | kick start | diesel warm-up |
| `stopEngine()` | stops the car engine | stops the motorcycle engine | stops the truck engine |
| `displayInfo()` | calls `super.displayInfo()`, then prints doors and fuel | calls `super.displayInfo()`, then prints sidecar | calls `super.displayInfo()`, then prints capacity and axles |

`startEngine()` and `stopEngine()` are abstract in `Vehicle`, so every subclass must implement them. `displayInfo()` is a concrete method that subclasses extend.

### Access modifiers
- `private`: `brand`, `driver` in `Vehicle`; all subclass-specific fields; all `Driver` fields. Other classes access them through getters and setters (encapsulation).
- `protected`: `year` in `Vehicle`, available to subclasses.
- default (package-private): `Vehicle.hasDriver()` and `Driver.getLicenseNumber()`, which are visible only inside the package.
- `public`: constructors, overridden methods and getters or setters that form the public interface.

## C. Instructions to Compile and Run

```bash
cd src
javac *.java
java Main
```

## D. Screenshots

Program output:

```text
----------------------------------------
Car Toyota: engine started with the push of a button.
Brand: Toyota, year: 2022
Type: Car, doors: 4, fuel: Petrol
Car Toyota: engine stopped.
----------------------------------------
Motorcycle Harley-Davidson: engine started with a kick.
Brand: Harley-Davidson, year: 2020
Type: Motorcycle, sidecar: no
Motorcycle Harley-Davidson: engine stopped.
----------------------------------------
Truck Volvo: diesel engine started, warming up.
Brand: Volvo, year: 2019
Type: Truck, capacity: 18.5 t, axles: 3
Truck Volvo: engine stopped.
----------------------------------------
Car BMW: engine started with the push of a button.
Brand: BMW, year: 2023
Type: Car, doors: 2, fuel: Electric
Car BMW: engine stopped.
========================================
Driver information:
Toyota -> Driver: Aidar Nurlanov, license: KZ-123456
Harley-Davidson -> Driver: Kirill Lapshin, license: KZ-654321
Volvo -> Driver: Aidar Nurlanov, license: KZ-123456
BMW -> No driver assigned to BMW
```

![Program output](docs/screenshots/output.png)

## E. Reflection

Inheritance simplified the design because the fields and behavior shared by all vehicles (`brand`, `year`, the driver reference and `displayInfo()`) are written once in `Vehicle` instead of being duplicated in `Car`, `Motorcycle` and `Truck`. Making `Vehicle` abstract also forces every new vehicle type to provide its own engine behavior, and it lets `Main` store all vehicle types in one `Vehicle[]` array and process them in a single loop.

Method overriding allowed each subclass to customize behavior while keeping the same interface. Calling `startEngine()` on a `Vehicle` reference runs the version of the actual object (polymorphism), and `displayInfo()` in the subclasses reuses the parent version through `super.displayInfo()` and only adds its own details. The main challenge with access modifiers was choosing the right level of visibility. `protected` exposes a field to all subclasses and to the whole package, which weakens encapsulation, so I kept most fields `private` and used getters. Default access is easy to use by accident, because it works inside the package but silently blocks access from other packages.
