# Assignment 2: Vehicle Management System

A Java console application that shows inheritance, abstraction, method overriding, composition and aggregation on the example of vehicles and their drivers.

## Table of Contents
1. [Project Overview](#a-project-overview)
2. [Class Hierarchy](#b-class-hierarchy)
3. [How to Compile and Run](#c-instructions-to-compile-and-run)
4. [Screenshots](#d-screenshots)
5. [Reflection](#e-reflection)
6. [Repository Structure](#repository-structure)

---

## A. Project Overview

The program stores different types of vehicles in one array, starts and stops their engines, prints their data and shows who drives each vehicle.

| Class | Purpose |
|-------|---------|
| `Vehicle` | Abstract superclass: brand, year, driver and common methods |
| `Car` | Vehicle with doors and fuel type |
| `Motorcycle` | Vehicle with or without a sidecar |
| `Truck` | Vehicle with load capacity and axles |
| `ElectricCar` | Bonus: subclass of `Car` with a battery (multi-level inheritance) |
| `Driver` | Person with a name and a license number |
| `Main` | Creates the objects, fills the array and prints the results |

### OOP concepts used

| Concept | Where it is used |
|---------|------------------|
| Abstraction | `Vehicle` is abstract, so `new Vehicle(...)` is not allowed. It declares `startEngine()` and `stopEngine()` without a body |
| Direct inheritance | `Car`, `Motorcycle` and `Truck` extend `Vehicle` |
| Indirect inheritance | `ElectricCar` extends `Car`, so it also inherits from `Vehicle` |
| Constructor chaining | Every subclass constructor starts with `super(...)` |
| Method overriding | Each subclass has its own `startEngine()`, `stopEngine()` and `displayInfo()` |
| Composition ("has-a") | Each `Vehicle` has a `Driver` field |
| Aggregation | One `Driver` object is shared by several vehicles |
| Array of objects | `Vehicle[]` stores all vehicle types together |

---

## B. Class Hierarchy

![UML class diagram](docs/uml-diagram.png)

```
Vehicle (abstract)
├── Car
│   └── ElectricCar
├── Motorcycle
└── Truck
```

### Superclass `Vehicle`

- **Fields:** `brand` (`String`), `year` (`int`), `driver` (`Driver`)
- **Constructor:** `Vehicle(String brand, int year)` checks the values and initializes the fields. The driver is assigned later with `setDriver()`.
- **Abstract methods:** `startEngine()`, `stopEngine()`
- **Concrete methods:** `displayInfo()` prints the brand and year, `displayDriver()` prints the driver or "not assigned"

### Subclasses

| Class | Extends | Additional fields | Constructor call |
|-------|---------|-------------------|------------------|
| `Car` | `Vehicle` | `doors`, `fuelType` | `super(brand, year)` |
| `Motorcycle` | `Vehicle` | `hasSidecar` | `super(brand, year)` |
| `Truck` | `Vehicle` | `capacity` (tons), `numAxles` | `super(brand, year)` |
| `ElectricCar` | `Car` | `batteryCapacity` (kWh) | `super(brand, year, doors, "Electric")` |

When an `ElectricCar` is created, the constructors finish in this order: `Vehicle`, then `Car`, then `ElectricCar`.

### Overridden methods

| Method | `Car` | `Motorcycle` | `Truck` | `ElectricCar` |
|--------|-------|--------------|---------|---------------|
| `startEngine()` | starts with a key | starts with a button | starts diesel engine, checks air brakes | motor is on, no sound |
| `stopEngine()` | engine stopped | puts the side stand down | turns the parking brake on | motor is off |
| `displayInfo()` | adds doors and fuel type | adds sidecar | adds capacity and axles | adds battery |

`displayInfo()` calls `super.displayInfo()` first, so the code that prints the brand and year is written only once.

### Access modifiers

| Modifier | Where | Why |
|----------|-------|-----|
| `private` | `driver` and all subclass and `Driver` fields | Other classes can use them only through methods |
| `protected` | `brand`, `year` in `Vehicle` | Subclasses use them directly in their messages |
| default (no modifier) | `hasDriver()` in `Vehicle` | A small helper that is needed only inside this package |
| `public` | Classes, constructors, main methods | They are used by other classes |

### Vehicle and Driver relationship

Each `Vehicle` has a `Driver` field. This is the "has-a" relationship that the assignment calls composition. One driver can be assigned to many vehicles:

```java
car.setDriver(aslan);
truck.setDriver(aslan); // the same Driver object
```

In strict UML terms this link is **aggregation**, because the `Driver` is created outside the `Vehicle`, can be shared, and continues to exist without it. That is why the diagram uses a hollow diamond.

---

## C. Instructions to Compile and Run

Requires JDK 11 or newer.

```bash
cd src
javac *.java
java Main
```

In IntelliJ IDEA: open the project, mark `src` as *Sources Root* and run `Main.main()`.

---

## D. Screenshots

![Program output](docs/screenshots/output.png)

### What the output shows

| Check | Result |
|-------|--------|
| Each subclass works | All four types print their own start and stop messages |
| Constructor chaining | Brand and year are set by `Vehicle` and printed correctly for every subclass |
| Array processing | One loop works with four different types without errors |
| Aggregation | Aslan is the driver of both Toyota and Volvo, `countVehicles()` returns 2 |
| Vehicle without a driver | Prints "Driver: not assigned", no `NullPointerException` |
| Invalid data | A truck with capacity -5 is rejected with `IllegalArgumentException` |

---

## E. Reflection

Inheritance made the design simpler because the brand, year and driver are written only once, in `Vehicle`. The subclasses contain only what is different about them, for example doors in `Car` or axles in `Truck`. Adding `ElectricCar` was easy: it reused everything from `Car` and needed only a battery field. Method overriding made it possible to call `startEngine()` in one loop and get a different result for each type, without checking the type with `if`. The abstract methods also helped, because the compiler does not allow a normal subclass without its own `startEngine()` and `stopEngine()`.

The most difficult part was choosing the access modifiers. With `private` fields the subclasses cannot use `brand` directly, and with `protected` they can, but the field is also visible to every class in the same package, not only to subclasses. All classes here are in one package, so `protected` and default access behave the same way in this project, and the difference would appear only with several packages. For this reason only `brand` and `year` are `protected`, and everything else is `private` with getters. Another problem was a vehicle without a driver, which was solved with a `null` check in `displayDriver()`.

---

## Repository Structure

```
assignment2-vehicle-system/
├── src/
│   ├── Vehicle.java
│   ├── Car.java
│   ├── ElectricCar.java
│   ├── Motorcycle.java
│   ├── Truck.java
│   ├── Driver.java
│   └── Main.java
├── docs/
│   ├── screenshots/
│   │   └── output.png
│   └── uml-diagram.png
├── README.md
└── .gitignore
```
