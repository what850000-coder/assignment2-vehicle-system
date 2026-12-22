# Assignment 2: Vehicle Management System

## A. Project Overview
This project is a simple Vehicle Management System written in Java to practice Object-Oriented Programming (OOP) principles:
- **Abstraction**: `Vehicle` is an abstract class that defines common fields and requires subclasses to implement `startEngine()` and `stopEngine()`.
- **Inheritance**: `Car`, `Motorcycle`, and `Truck` extend `Vehicle` and reuse its fields and constructor using `super(...)`.
- **Composition and Aggregation**: Each `Vehicle` holds a reference to a `Driver` object (composition), and one `Driver` object can be assigned to multiple vehicles (aggregation — in `Main.java`, `driver1` is assigned to both `car` and `bike`).

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass)**
  - Fields: `brand` (`String`), `year` (`int`), `driver` (`Driver`) — marked `protected` so subclasses can access them directly.
  - Constructor: initializes `brand` and `year`, sets `driver` to `null`.
  - Abstract methods: `startEngine()`, `stopEngine()`.
  - Concrete methods: `displayInfo()`, `setDriver(Driver driver)`, `getDriver()`, and package-private `displayDriver()`.
- **`Car` (Subclass of `Vehicle`)**
  - Private fields: `doors` (`int`), `fuelType` (`String`).
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()` (using `super.displayInfo()`).
- **`Motorcycle` (Subclass of `Vehicle`)**
  - Private field: `hasSidecar` (`boolean`).
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Truck` (Subclass of `Vehicle`)**
  - Private fields: `capacity` (`double`), `numAxles` (`int`).
  - Overrides `startEngine()`, `stopEngine()`, and `displayInfo()`.
- **`Driver`**
  - Private fields: `name` (`String`), `licenseNumber` (`String`).
  - Methods: `getName()`, `getLicenseNumber()`, `displayDriverInfo()`.

### Access Modifiers Used
- `protected` in `Vehicle` (`brand`, `year`, `driver`) so child classes can directly read `brand` inside overridden methods without extra getters.
- `private` in `Car`, `Motorcycle`, `Truck`, and `Driver` to keep class-specific data encapsulated.
- Default (no modifier) on `displayDriver()` in `Vehicle` so classes in the same package (`Main`) can call it directly.
- `public` for constructors, classes, and methods that act as the main interface.

## C. Instructions to Compile and Run
Go to the `src` folder and run:
```bash
javac *.java
java Main
```

## D. Screenshots
<img width="1267" height="616" alt="image" src="https://github.com/user-attachments/assets/e59d8a8a-e258-4506-926f-aa4353449ec0" />


## E. Reflection Section
Using inheritance simplified the design because common fields (`brand`, `year`, `driver`) and shared driver logic stayed in one `Vehicle` superclass instead of being duplicated in `Car`, `Motorcycle`, and `Truck`. Storing all three types inside a single `Vehicle[]` array in `Main.java` also made it easy to process them in one loop. Method overriding allowed each vehicle type to print its own start/stop messages and display its specific details while still reusing `super.displayInfo()`.

The main challenge with `protected` and default (package-private) access modifiers was deciding what should stay hidden with `private` versus what subclasses or same-package classes need to see. Putting `brand` as `protected` worked smoothly for subclasses, while keeping `displayDriver()` default meant it can only be called inside the same package. I also had to remember to add `null` checks before calling methods on `Vehicle` array elements and `driver` references to prevent `NullPointerException`.
