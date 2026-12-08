| CS-665 | Software Design & Patterns |
|---|---|
| Name | Tiansheng Fu |
| Date | 12/06/2026 |
| Course | Fall 2026 |
| Assignment # | 6 |


# Assignment Overview

For Assignment 6, I revisited and refactored my **Assignment 2 (Delivery System)** project. The application simulates a retail shop that collaborates with freelance van, taxi, and scooter drivers to deliver products. When a delivery request is broadcast, the notification service informs qualifying registered drivers.

The goal of this refactoring was to improve the internal structure of the codebase while preserving its original external behavior. No graphical user interface is used; all functionality is verified through automated JUnit 4 tests and demonstrated in `Main.java`.

# GitHub Repository Link

*https://github.com/tsf25/METCS665_Refactoring.git*

---

# Task 1: Opportunities for Code Improvement

After reviewing my original Assignment 2 implementation against the refactoring techniques and SOLID principles covered in class, I identified **three main areas for improvement**:

### Area 1: Tight Coupling to Concrete Classes (DIP & ISP)
- **What was found:** Although the original project defined a `DeliveryObserver` interface, `Shop` stored a `List<Driver>` directly, and `DeliveryNotificationService` depended on the concrete `Shop` and `Driver` classes.
- **Reasoning:** According to the Dependency Inversion Principle (DIP), high-level workflow classes should depend on abstractions rather than concrete implementations. Tight coupling to concrete classes makes it harder to add new driver types, swap registry implementations, or test components in isolation.

### Area 2: Hardcoded Dispatch Logic (Violates OCP)
- **What was found:** `DeliveryNotificationService.broadcastDeliveryRequest()` contained a single hardcoded loop that notified every available driver.
- **Reasoning:** Because the dispatch rule was built directly into the service, adding a new routing policy—such as notifying only van drivers for large packages or scooter drivers for quick local deliveries—would require modifying `DeliveryNotificationService`. This violates the Open/Closed Principle (OCP).

### Area 3: Primitive Obsession for Vehicle Types
- **What was found:** The original `Driver` class had no vehicle type attribute. Vehicle categories were only represented informally as string prefixes inside driver IDs (such as `"VAN-1"`, `"TAXI-1"`, and `"SCOOTER-1"`).
- **Reasoning:** Using raw strings to represent a fixed set of categories is a classic **Primitive Obsession** code smell. It provides no compile-time type safety, makes typos easy to miss, and prevents dispatch logic from reliably filtering drivers by vehicle type.

*(Additional Cleanup: All original classes were placed in a single flat `edu.bu.met.cs665` package, and `pom.xml` targeted Java 8. Organizing classes into subpackages and upgrading to Java 25 were included to improve maintainability and meet Assignment 6 build requirements.)*

---

# Task 2: Details of Changes Made to the Code

### 1. Decoupled Core Classes Using Interfaces (Addressing Area 1)
- Introduced the **`DeliveryDriver`** interface (extending `DeliveryObserver`) to define the core driver contract: `getDriverId()`, `getVehicleType()`, `isAvailable()`, and `notifyDelivery()`.
- Introduced the **`DriverRegistry`** interface (`registerDriver`, `removeDriver`, `getDrivers`) and updated `Shop` to implement it.
- Updated `Shop` and `DeliveryNotificationService` to depend on `DeliveryDriver` and `DriverRegistry` instead of concrete classes.
- Added a null check in `Driver.notifyDelivery()` so invalid null requests cannot be recorded.

### 2. Extracted Dispatch Logic Using the Strategy Pattern (Addressing Area 2)
- Created the **`DispatchStrategy`** interface with `dispatch(DeliveryRequest, List<DeliveryDriver>)`.
- Implemented **`BroadcastAvailableStrategy`** as the default strategy, preserving the exact original Assignment 2 behavior of notifying all available drivers.
- Implemented **`VehicleTypeDispatchStrategy`** to notify only available drivers whose vehicle matches a target `VehicleType`.
- Updated `DeliveryNotificationService` to hold a `DispatchStrategy` reference, delegate broadcasting to it, and allow changing strategies at runtime via `setDispatchStrategy()`.

### 3. Replaced String Type Codes with an Enum (Addressing Area 3)
- Created the **`VehicleType`** enum (`VAN`, `TAXI`, `SCOOTER`).
- Added a validated `vehicleType` field to `Driver` and updated its constructor to require a non-null `VehicleType`.

### 4. Package Organization and Java 25 Upgrade
- Reorganized the flat codebase into four focused subpackages:
  - `edu.bu.met.cs665.model` — `DeliveryRequest`, `VehicleType`
  - `edu.bu.met.cs665.driver` — `DeliveryObserver`, `DeliveryDriver`, `Driver`
  - `edu.bu.met.cs665.dispatch` — `DispatchStrategy`, `BroadcastAvailableStrategy`, `VehicleTypeDispatchStrategy`
  - `edu.bu.met.cs665.service` — `DriverRegistry`, `Shop`, `DeliveryNotificationService`
  - `edu.bu.met.cs665` — `Main`
- Updated `pom.xml` to `<maven.compiler.release>25</maven.compiler.release>`.

---

# Design Patterns & UML Class Diagrams

The refactored system combines two behavioral design patterns while favoring composition over concrete class inheritance:

- **Observer Pattern:** `DeliveryObserver` and `DeliveryDriver` define the notification contract implemented by `Driver`, allowing multiple drivers to be notified of a single `DeliveryRequest`.
- **Strategy Pattern:** `DeliveryNotificationService` delegates driver selection and notification to a swappable `DispatchStrategy` (`BroadcastAvailableStrategy` or `VehicleTypeDispatchStrategy`).

To keep the diagrams clear and readable, the UML model is split into two class diagrams included in the submission PDF:

1. **Diagram 1 – Observer Pattern & Driver Registry:** Illustrates `DeliveryObserver`, `DeliveryDriver`, `Driver`, `VehicleType`, `DeliveryRequest`, `DriverRegistry`, and `Shop`.
2. **Diagram 2 – Strategy Pattern & Notification Service:** Illustrates `DeliveryNotificationService`, `DispatchStrategy`, `BroadcastAvailableStrategy`, `VehicleTypeDispatchStrategy`, and their abstractions.

---

# Unit Testing

`DeliverySystemTest.java` includes **7 JUnit 4 tests**. The first five preserve the original Assignment 2 test scenarios to confirm existing behavior is unchanged, and the last two verify the refactored Strategy behavior:

1. `testBroadcastNotifiesFiveDrivers` — Verifies broadcasting a request to five registered drivers.
2. `testUnavailableDriverIsNotNotified` — Verifies unavailable drivers are skipped.
3. `testDuplicateRegistration` — Verifies duplicate registrations do not cause duplicate notifications.
4. `testRemovedDriverIsNotNotified` — Verifies removed drivers are no longer notified.
5. `testDriverReceivesMultipleRequests` — Verifies a driver records multiple delivery requests in order.
6. `testVehicleTypeDispatchStrategyOnlyNotifiesMatchingDrivers` — Verifies filtering by `VehicleType` while skipping unavailable drivers.
7. `testSwitchDispatchStrategyAtRuntime` — Verifies changing the active `DispatchStrategy` at runtime.

---

# References

- Refactoring.Guru – What is Refactoring: https://refactoring.guru/refactoring
- Baeldung – A Solid Guide to SOLID Principles in Java: https://www.baeldung.com/solid-principles
- Refactoring.Guru – Primitive Obsession (Code Smell): https://refactoring.guru/smells/primitive-obsession
- Refactoring.Guru – Replace Type Code with Class: https://refactoring.guru/replace-type-code-with-class
- Refactoring.Guru – Strategy Pattern: https://refactoring.guru/design-patterns/strategy
- BUMET CS665  Refactoring Lecturing Slides 
- CS-665 Assignment Template: https://github.com/edorsini/cs-665-project-template