# Assignment 2: Vehicle Management System

Author: Lapshin Kirill, ST-2607
Course: Object-Oriented Programming, Astana IT University

## A. Project Overview

### What is this project
This is a small Java program about vehicles and drivers. There are three types of vehicles: a car, a motorcycle and a truck. Every vehicle can have a driver. The program creates a few vehicles, gives them drivers, puts them all in one array, and then starts the engine, shows the info and stops the engine for each one.

I made it to practice the main OOP ideas: inheritance, abstraction, composition and aggregation.

### What I used
- **Abstraction:** `Vehicle` is an abstract class. It has two abstract methods (`startEngine()` and `stopEngine()`) and one normal method (`displayInfo()`).
- **Inheritance:** `Car`, `Motorcycle` and `Truck` extend `Vehicle` and call `super(brand, year)` in their constructors.
- **Composition:** every `Vehicle` has a `Driver` inside it. The driver is stored in a private field and we work with it through `setDriver()` and `getDriver()`.
- **Aggregation:** one `Driver` can be used by many vehicles. In `Main`, the same driver drives both the car and the truck.
- **Null safety:** if a vehicle has no driver, the program prints a message instead of crashing.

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
    }
    Vehicle <|-- Car
    Vehicle <|-- Motorcycle
    Vehicle <|-- Truck
    Vehicle o-- Driver
```

### Superclass and subclasses
- `Vehicle` is the main (abstract) class. It keeps the brand, the year and the driver. You can't create a `Vehicle` object directly.
- `Car` adds the number of doors and the fuel type.
- `Motorcycle` adds `hasSidecar`.
- `Truck` adds the capacity and the number of axles.
- `Driver` is a separate class with a name and a license number.

### Overridden methods
- `startEngine()` and `stopEngine()` are abstract in `Vehicle`, so each subclass has to write its own version. For example, the car starts with a button, the motorcycle with a kick and the truck warms up its diesel engine.
- `displayInfo()` is overridden in all three subclasses. It first calls `super.displayInfo()` to print the brand and year, and then prints the extra fields of that vehicle.

### Access modifiers
- `private`: `brand` and `driver` in `Vehicle`, all fields of the subclasses and all fields of `Driver`. Other classes use getters and setters.
- `protected`: `year` in `Vehicle`, so subclasses can use it directly.
- default (no modifier): `hasDriver()` in `Vehicle` and `getLicenseNumber()` in `Driver`. They can be used only inside the same package.
- `public`: constructors, overridden methods, getters and setters.

## C. How to Compile and Run

```bash
cd src
javac *.java
java Main
```

Or just open the project in IntelliJ IDEA and run `Main.java`.

## D. Screenshots

This is the output of the program:

![Program output](docs/screenshots/output.png)

On the screenshot you can see that all four vehicles start and stop, their info is printed, and the drivers are shown at the end. The BMW has no driver, so the program prints "No driver assigned to BMW". Aidar Nurlanov is used for two vehicles (Toyota and Volvo).

## E. Reflection

Inheritance made the design much easier. The things that every vehicle has (brand, year, driver and the `displayInfo()` method) are written only once in `Vehicle`, and I don't need to copy them into each class. Also, because all vehicles are `Vehicle`, I could put a car, a motorcycle and a truck into one array and go through them with one loop.

Method overriding let each vehicle behave in its own way. When I call `startEngine()` on a `Vehicle`, Java runs the method of the real object, so the car, the motorcycle and the truck print different messages. In `displayInfo()` I used `super.displayInfo()` so I didn't have to repeat the brand and year code.

The hardest part was the access modifiers. At first it was not clear when to use `protected` and when `private`. I found that `protected` opens the field for all subclasses and the whole package, so it is better to keep most fields `private` and use getters. The default access was also confusing, because it works fine inside one package but you can't use it from other packages, and it is easy to forget this.
