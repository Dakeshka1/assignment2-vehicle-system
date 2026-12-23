# Vehicle Management System (Assignment 2)

## A. Project Overview
This project is a Java-based **Vehicle Management System** designed to demonstrate core Object-Oriented Programming (OOP) principles:
- **Abstraction:** Implemented via the `abstract class Vehicle`, which defines common attributes and abstract behaviors (`startEngine()`, `stopEngine()`) without exposing implementation details.
- **Inheritance:** `Car`, `Motorcycle`, and `Truck` extend `Vehicle`, reusing shared properties (`brand`, `year`) and constructor logic via `super()`.
- **Composition & Aggregation:** Each `Vehicle` holds a reference to a `Driver` object, while a single `Driver` instance can be associated with multiple `Vehicle` objects.

## B. Class Hierarchy
- **`Vehicle` (Abstract Superclass):** Defines `protected` fields (`brand`, `year`, `driver`), constructor `Vehicle(String, int)`, concrete method `displayInfo()`, and abstract methods `startEngine()` and `stopEngine()`.
- **`Car` (Subclass):** Adds `doors` and `fuelType`. Overrides engine methods and extends `displayInfo()`.
- **`Motorcycle` (Subclass):** Adds `hasSidecar`. Overrides engine methods for motorcycle behavior.
- **`Truck` (Subclass):** Adds `capacity` and `numAxles`. Overrides engine methods for heavy-duty vehicles.
- **`Driver` (Associated Class):** Stores `name` and `licenseNumber` with `displayDriverInfo()`.
- **Access Modifiers:** `protected` is used in `Vehicle` so subclasses can directly access `brand` and `year`. `private` is used in subclasses and `Driver` to enforce encapsulation.

## C. Instructions to Compile and Run
1. Navigate to the `src` directory:
   ```bash
   cd src
   ```
2. Compile all Java source files:
   ```bash
   javac *.java
   ```
3. Run the main application:
   ```bash
   java Main
   ```

## D. Screenshots
![Program Output](docs/screenshots/img.png)

## E. Reflection
Using inheritance significantly simplified the system design by eliminating duplicate code for common attributes like `brand` and `year` across all vehicle types, while allowing polymorphic processing inside a single `Vehicle[]` array in `Main`. Method overriding made it straightforward to customize how each specific vehicle starts, stops, and prints its unique specifications without altering the core loop structure.

During implementation, choosing between `protected` and default (package-private) access modifiers required careful consideration. While default access works when all classes reside in the same package, explicitly using `protected` clearly communicates that fields are intended for subclasses even if the project scales across multiple packages, whereas keeping subclass-specific fields `private` prevents unintended external modifications.